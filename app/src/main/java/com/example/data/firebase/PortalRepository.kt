package com.example.data.firebase

import android.content.Context
import com.example.R
import com.example.data.model.AnnouncementDoc
import com.example.data.model.BookmarkItem
import com.example.data.model.ChapterDoc
import com.example.data.model.CustomTestDoc
import com.example.data.model.McqDoc
import com.example.data.model.PastPaperDoc
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc
import com.example.data.model.TestResultRecord
import com.example.data.model.UserProfile
import com.example.data.seed.CurriculumSeedRegistry
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.cancellation.CancellationException

class PortalRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    companion object {
        const val BOOTSTRAPPED_ADMIN_EMAIL = "ufifugjxch@gmail.com"
    }

    private fun requireUserId(): String {
        return auth.currentUser?.uid?.takeIf { it.isNotBlank() }
            ?: throw IllegalStateException("صارف کا گوگل اکاؤنٹ سے لاگ ان ہونا ضروری ہے۔")
    }

    suspend fun checkIsAdmin(userId: String): Boolean {
        val currentUser = auth.currentUser ?: return false
        if (currentUser.uid != userId) return false
        if (currentUser.isEmailVerified && currentUser.email.equals(BOOTSTRAPPED_ADMIN_EMAIL, ignoreCase = true)) {
            return true
        }
        return try {
            val doc = db.collection("admins").document(userId).get().await()
            doc.exists()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, "admins/$userId")
            false
        }
    }

    suspend fun ensureUserProfileExists(userId: String) {
        try {
            val currentUser = auth.currentUser ?: return
            if (currentUser.uid != userId) return
            val docRef = db.collection("users").document(userId)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                val safeName = (currentUser.displayName?.takeIf { it.isNotBlank() } ?: "ہمالیا طالب علم")
                    .take(80)
                val photo = currentUser.photoUrl?.toString()?.take(500)
                val payload = buildMap<String, Any> {
                    put("userId", userId)
                    put("fullName", safeName)
                    put("rollNumber", "")
                    put("academicYear", 1)
                    if (!photo.isNullOrBlank()) put("photoUrl", photo)
                    put("darkTheme", false)
                    put("nastaliqFont", true)
                    put("createdAt", FieldValue.serverTimestamp())
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                docRef.set(payload).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$userId")
        }
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        require(userId.isNotBlank()) { "User ID must not be blank" }
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else null
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.GET, path, userId)
                    throw error
                }
        )
    }

    suspend fun updateUserProfile(
        userId: String,
        fullName: String,
        rollNumber: String,
        academicYear: Int,
        darkTheme: Boolean,
        nastaliqFont: Boolean
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Unauthorized profile update" }
            val safeName = fullName.trim().take(80).ifEmpty { "طالب علم" }
            val safeRoll = rollNumber.trim().take(30)
            val safeYear = academicYear.coerceIn(1, 3)
            db.collection("users").document(uid).update(
                mapOf(
                    "fullName" to safeName,
                    "rollNumber" to safeRoll,
                    "academicYear" to safeYear,
                    "darkTheme" to darkTheme,
                    "nastaliqFont" to nastaliqFont,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    fun observeBookmarks(userId: String): Flow<List<BookmarkItem>> = flow {
        require(userId.isNotBlank())
        val path = "users/$userId/bookmarks"
        emitAll(
            db.collection("users").document(userId).collection("bookmarks")
                .snapshots()
                .map { snap ->
                    snap.toObjects(BookmarkItem::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun toggleBookmark(
        userId: String,
        itemId: String,
        itemType: String,
        titleUrdu: String,
        subjectName: String,
        year: Int,
        currentlyBookmarked: Boolean
    ): Result<Unit> {
        val safeDocId = "${itemType}_${itemId}".replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120)
        val path = "users/$userId/bookmarks/$safeDocId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid).collection("bookmarks").document(safeDocId)
            if (currentlyBookmarked) {
                docRef.delete().await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "itemId" to itemId.take(128),
                    "itemType" to itemType,
                    "titleUrdu" to titleUrdu.trim().take(500).ifEmpty { "محفوظ سوال" },
                    "subjectName" to subjectName.trim().take(120).ifEmpty { "الیکٹریکل" },
                    "year" to year.coerceIn(1, 3),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    fun observeTestResults(userId: String): Flow<List<TestResultRecord>> = flow {
        require(userId.isNotBlank())
        val path = "users/$userId/test_results"
        emitAll(
            db.collection("users").document(userId).collection("test_results")
                .snapshots()
                .map { snap ->
                    snap.toObjects(TestResultRecord::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun saveTestResult(userId: String, record: TestResultRecord): Result<Unit> {
        val path = "users/$userId/test_results"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid).collection("test_results").document()
            val payload = mapOf(
                "userId" to uid,
                "testTitle" to record.testTitle.trim().take(150).ifEmpty { "آن لائن ٹیسٹ" },
                "year" to record.year.coerceIn(0, 3),
                "subjectId" to record.subjectId.take(128),
                "subjectName" to record.subjectName.trim().take(120).ifEmpty { "الیکٹریکل" },
                "chapterTitle" to record.chapterTitle.trim().take(150),
                "totalQuestions" to record.totalQuestions.coerceIn(1, 100),
                "correctCount" to record.correctCount.coerceIn(0, record.totalQuestions.coerceIn(1, 100)),
                "incorrectCount" to record.incorrectCount.coerceIn(0, record.totalQuestions.coerceIn(1, 100)),
                "obtainedMarks" to record.obtainedMarks.coerceIn(0, 100),
                "percentage" to record.percentage.coerceIn(0, 100),
                "durationSeconds" to record.durationSeconds.coerceIn(0, 14400),
                "wrongExplanations" to record.wrongExplanations.take(50),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    // --- Published Catalog Streams (Merged with verified DAE Electrical Curriculum Seed) ---

    fun observeSubjects(userId: String): Flow<List<SubjectDoc>> = observePublishedCatalog(
        collection = "subjects",
        userId = userId,
        clazz = SubjectDoc::class.java,
        seed = CurriculumSeedRegistry.allSubjects,
        idSelector = { it.id },
        sorter = { list -> list.sortedWith(compareBy<SubjectDoc> { it.year }.thenBy { it.orderIndex }) }
    )

    fun observeChapters(userId: String): Flow<List<ChapterDoc>> = observePublishedCatalog(
        collection = "chapters",
        userId = userId,
        clazz = ChapterDoc::class.java,
        seed = CurriculumSeedRegistry.allChapters,
        idSelector = { it.id },
        sorter = { list -> list.sortedWith(compareBy<ChapterDoc> { it.year }.thenBy { it.chapterNumber }) }
    )

    fun observeQuestions(userId: String): Flow<List<QuestionDoc>> = observePublishedCatalog(
        collection = "questions",
        userId = userId,
        clazz = QuestionDoc::class.java,
        seed = CurriculumSeedRegistry.allQuestions,
        idSelector = { it.id },
        sorter = { list -> list.sortedBy { it.year } }
    )

    fun observeMcqs(userId: String): Flow<List<McqDoc>> = observePublishedCatalog(
        collection = "mcqs",
        userId = userId,
        clazz = McqDoc::class.java,
        seed = CurriculumSeedRegistry.allMcqs,
        idSelector = { it.id },
        sorter = { list -> list.sortedBy { it.year } }
    )

    fun observePastPapers(userId: String): Flow<List<PastPaperDoc>> = observePublishedCatalog(
        collection = "past_papers",
        userId = userId,
        clazz = PastPaperDoc::class.java,
        seed = CurriculumSeedRegistry.allPastPapers,
        idSelector = { it.id },
        sorter = { list -> list.sortedWith(compareBy<PastPaperDoc> { it.year }.thenByDescending { it.examYear }) }
    )

    fun observeCustomTests(userId: String): Flow<List<CustomTestDoc>> = observePublishedCatalog(
        collection = "custom_tests",
        userId = userId,
        clazz = CustomTestDoc::class.java,
        seed = CurriculumSeedRegistry.allCustomTests,
        idSelector = { it.id },
        sorter = { list -> list.sortedBy { it.year } }
    )

    fun observeAnnouncements(userId: String): Flow<List<AnnouncementDoc>> = observePublishedCatalog(
        collection = "announcements",
        userId = userId,
        clazz = AnnouncementDoc::class.java,
        seed = CurriculumSeedRegistry.allAnnouncements,
        idSelector = { it.id },
        sorter = { list -> list.sortedByDescending { it.createdAt?.seconds ?: 0L } }
    )

    private fun <T : Any> observePublishedCatalog(
        collection: String,
        userId: String,
        clazz: Class<T>,
        seed: List<T>,
        idSelector: (T) -> String,
        sorter: (List<T>) -> List<T>
    ): Flow<List<T>> = flow {
        require(userId.isNotBlank())
        emitAll(
            db.collection(collection)
                .whereEqualTo("published", true)
                .snapshots()
                .map { snapshot ->
                    val cloudItems = snapshot.toObjects(clazz, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    val merged = LinkedHashMap<String, T>()
                    seed.forEach { merged[idSelector(it)] = it }
                    cloudItems.forEach { merged[idSelector(it)] = it }
                    sorter(merged.values.toList())
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, collection, userId)
                    throw error
                }
        )
    }

    // --- Admin Panel CRUD Operations ---

    suspend fun adminAddAnnouncement(titleUrdu: String, bodyUrdu: String, yearFilter: Int, priority: String): Result<Unit> {
        return try {
            val uid = requireUserId()
            val docRef = db.collection("announcements").document()
            val payload = mapOf(
                "titleUrdu" to titleUrdu.trim().take(200),
                "bodyUrdu" to bodyUrdu.trim().take(3000),
                "yearFilter" to yearFilter.coerceIn(0, 3),
                "priority" to if (priority == "IMPORTANT") "IMPORTANT" else "NORMAL",
                "published" to true,
                "authorId" to uid,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "announcements")
            Result.failure(e)
        }
    }

    suspend fun adminAddSubject(
        year: Int,
        code: String,
        titleUrdu: String,
        titleEnglish: String,
        descriptionUrdu: String,
        bookSummaryUrdu: String,
        pdfUrl: String?
    ): Result<Unit> {
        return try {
            val uid = requireUserId()
            val docRef = db.collection("subjects").document()
            val cleanPdf = pdfUrl?.trim()?.takeIf { it.isNotBlank() }?.take(500)
            val payload = buildMap<String, Any> {
                put("year", year.coerceIn(1, 3))
                put("code", code.trim().take(30))
                put("titleUrdu", titleUrdu.trim().take(150))
                put("titleEnglish", titleEnglish.trim().take(150))
                put("descriptionUrdu", descriptionUrdu.trim().take(1000))
                put("bookSummaryUrdu", bookSummaryUrdu.trim().take(4000))
                if (cleanPdf != null) put("pdfUrl", cleanPdf)
                put("orderIndex", 10)
                put("published", true)
                put("authorId", uid)
                put("createdAt", FieldValue.serverTimestamp())
                put("updatedAt", FieldValue.serverTimestamp())
            }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "subjects")
            Result.failure(e)
        }
    }

    suspend fun adminAddChapter(
        subjectId: String,
        year: Int,
        chapterNumber: Int,
        titleUrdu: String,
        titleEnglish: String,
        explanationUrdu: String,
        formulasText: String,
        numericalsText: String,
        notesUrdu: String,
        pdfUrl: String?
    ): Result<Unit> {
        return try {
            val uid = requireUserId()
            val docRef = db.collection("chapters").document()
            val cleanPdf = pdfUrl?.trim()?.takeIf { it.isNotBlank() }?.take(500)
            val payload = buildMap<String, Any> {
                put("subjectId", subjectId.take(128))
                put("year", year.coerceIn(1, 3))
                put("chapterNumber", chapterNumber.coerceIn(1, 100))
                put("titleUrdu", titleUrdu.trim().take(200))
                put("titleEnglish", titleEnglish.trim().take(200))
                put("explanationUrdu", explanationUrdu.trim().take(12000))
                put("definitionsUrdu", "")
                put("formulasText", formulasText.trim().take(4000))
                put("numericalsText", numericalsText.trim().take(8000))
                put("practicalDiagramType", "OHM_CIRCUIT")
                put("practicalExplanationUrdu", "")
                put("summaryUrdu", "")
                put("notesUrdu", notesUrdu.trim().take(8000))
                if (cleanPdf != null) put("pdfUrl", cleanPdf)
                put("published", true)
                put("authorId", uid)
                put("createdAt", FieldValue.serverTimestamp())
                put("updatedAt", FieldValue.serverTimestamp())
            }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "chapters")
            Result.failure(e)
        }
    }

    suspend fun adminAddQuestion(
        subjectId: String,
        chapterId: String,
        year: Int,
        questionType: String,
        questionUrdu: String,
        answerUrdu: String,
        marks: Int,
        frequentInPastPapers: Boolean
    ): Result<Unit> {
        return try {
            val uid = requireUserId()
            val docRef = db.collection("questions").document()
            val safeType = if (questionType in listOf("SHORT", "LONG", "NUMERICAL")) questionType else "SHORT"
            val payload = mapOf(
                "subjectId" to subjectId.take(128),
                "chapterId" to chapterId.take(128),
                "year" to year.coerceIn(1, 3),
                "questionType" to safeType,
                "questionUrdu" to questionUrdu.trim().take(1500),
                "answerUrdu" to answerUrdu.trim().take(8000),
                "important" to true,
                "frequentInPastPapers" to frequentInPastPapers,
                "marks" to marks.coerceIn(1, 30),
                "published" to true,
                "authorId" to uid,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "questions")
            Result.failure(e)
        }
    }

    suspend fun adminAddMcq(
        subjectId: String,
        chapterId: String,
        year: Int,
        questionUrdu: String,
        options: List<String>,
        correctIndex: Int,
        explanationUrdu: String
    ): Result<Unit> {
        return try {
            val uid = requireUserId()
            require(options.size == 4 && options.all { it.isNotBlank() }) { "تمام چار اختیارات پر کرنا ضروری ہے" }
            val docRef = db.collection("mcqs").document()
            val payload = mapOf(
                "subjectId" to subjectId.take(128),
                "chapterId" to chapterId.take(128),
                "year" to year.coerceIn(1, 3),
                "questionUrdu" to questionUrdu.trim().take(1000),
                "options" to options.map { it.trim().take(250) },
                "correctIndex" to correctIndex.coerceIn(0, 3),
                "explanationUrdu" to explanationUrdu.trim().take(2000),
                "published" to true,
                "authorId" to uid,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "mcqs")
            Result.failure(e)
        }
    }

    suspend fun adminAddPastPaper(
        subjectId: String,
        subjectNameUrdu: String,
        year: Int,
        examYear: Int,
        sessionUrdu: String,
        titleUrdu: String,
        questionsUrdu: String,
        solutionsUrdu: String,
        pdfUrl: String?
    ): Result<Unit> {
        return try {
            val uid = requireUserId()
            val docRef = db.collection("past_papers").document()
            val cleanPdf = pdfUrl?.trim()?.takeIf { it.isNotBlank() }?.take(500)
            val payload = buildMap<String, Any> {
                put("subjectId", subjectId.take(128))
                put("subjectNameUrdu", subjectNameUrdu.trim().take(150))
                put("year", year.coerceIn(1, 3))
                put("examYear", examYear.coerceIn(2000, 2035))
                put("sessionUrdu", sessionUrdu.trim().take(40))
                put("titleUrdu", titleUrdu.trim().take(200))
                put("questionsUrdu", questionsUrdu.trim().take(10000))
                put("solutionsUrdu", solutionsUrdu.trim().take(12000))
                if (cleanPdf != null) put("pdfUrl", cleanPdf)
                put("published", true)
                put("authorId", uid)
                put("createdAt", FieldValue.serverTimestamp())
                put("updatedAt", FieldValue.serverTimestamp())
            }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "past_papers")
            Result.failure(e)
        }
    }

    suspend fun adminAddCustomTest(
        year: Int,
        subjectId: String,
        subjectNameUrdu: String,
        titleUrdu: String,
        instructionsUrdu: String,
        durationMinutes: Int,
        mcqIds: List<String>
    ): Result<Unit> {
        return try {
            val uid = requireUserId()
            val safeMcqIds = mcqIds.take(100)
            val docRef = db.collection("custom_tests").document()
            val payload = mapOf(
                "year" to year.coerceIn(1, 3),
                "subjectId" to subjectId.take(128),
                "subjectNameUrdu" to subjectNameUrdu.trim().take(150),
                "titleUrdu" to titleUrdu.trim().take(200),
                "instructionsUrdu" to instructionsUrdu.trim().take(2000),
                "durationMinutes" to durationMinutes.coerceIn(1, 180),
                "questionCount" to safeMcqIds.size.coerceIn(1, 100),
                "mcqIds" to safeMcqIds,
                "published" to true,
                "authorId" to uid,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "custom_tests")
            Result.failure(e)
        }
    }

    suspend fun adminDeleteDocument(collection: String, documentId: String): Result<Unit> {
        return try {
            requireUserId()
            db.collection(collection).document(documentId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, "$collection/$documentId")
            Result.failure(e)
        }
    }

    suspend fun adminSyncCurriculumSeedToCloud(): Result<Unit> {
        return try {
            val uid = requireUserId()
            val batch = db.batch()
            CurriculumSeedRegistry.allSubjects.forEach { s ->
                batch.set(
                    db.collection("subjects").document(s.id),
                    mapOf(
                        "year" to s.year,
                        "code" to s.code,
                        "titleUrdu" to s.titleUrdu,
                        "titleEnglish" to s.titleEnglish,
                        "descriptionUrdu" to s.descriptionUrdu,
                        "bookSummaryUrdu" to s.bookSummaryUrdu,
                        "orderIndex" to s.orderIndex,
                        "published" to true,
                        "authorId" to uid,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }
            CurriculumSeedRegistry.allAnnouncements.forEach { a ->
                batch.set(
                    db.collection("announcements").document(a.id),
                    mapOf(
                        "titleUrdu" to a.titleUrdu,
                        "bodyUrdu" to a.bodyUrdu,
                        "yearFilter" to a.yearFilter,
                        "priority" to a.priority,
                        "published" to true,
                        "authorId" to uid,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "curriculum_sync")
            Result.failure(e)
        }
    }

    private fun logStreamErrorIfActive(
        error: Throwable,
        opType: OperationType,
        path: String,
        expectedUid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == expectedUid) {
            handleFirestoreError(exceptionToLog, opType, path)
        }
    }
}
