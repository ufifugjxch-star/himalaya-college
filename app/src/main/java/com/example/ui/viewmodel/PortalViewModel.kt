package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.firebase.PortalRepository
import com.example.data.model.AnnouncementDoc
import com.example.data.model.BookmarkItem
import com.example.data.model.ChapterDoc
import com.example.data.model.CustomTestDoc
import com.example.data.model.McqDoc
import com.example.data.model.OfflineSavedDoc
import com.example.data.model.PastPaperDoc
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc
import com.example.data.model.TestResultRecord
import com.example.data.model.UiState
import com.example.data.model.UserProfile
import com.example.data.offline.OfflineLibraryManager
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

data class ActiveTestSession(
    val testTitle: String,
    val year: Int,
    val subjectId: String,
    val subjectName: String,
    val chapterTitle: String,
    val mcqs: List<McqDoc>,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val currentIndex: Int = 0,
    val totalDurationSeconds: Int,
    val remainingSeconds: Int,
    val isFinished: Boolean = false
)

class PortalViewModel(
    private val repository: PortalRepository,
    private val offlineManager: OfflineLibraryManager,
    val currentUserId: String
) : ViewModel() {

    private companion object {
        const val TAG = "PortalViewModel"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }

    val userProfile: StateFlow<UiState<UserProfile?>> = repository.observeUserProfile(currentUserId)
        .toUiStateFlow("پروفائل لوڈ کرنے میں خرابی")

    val bookmarks: StateFlow<UiState<List<BookmarkItem>>> = repository.observeBookmarks(currentUserId)
        .toUiStateFlow("بک مارکس لوڈ کرنے میں خرابی")

    val testResults: StateFlow<UiState<List<TestResultRecord>>> = repository.observeTestResults(currentUserId)
        .toUiStateFlow("ٹیسٹ نتائج لوڈ کرنے میں خرابی")

    val subjects: StateFlow<UiState<List<SubjectDoc>>> = repository.observeSubjects(currentUserId)
        .toUiStateFlow("مضامین لوڈ کرنے میں خرابی")

    val chapters: StateFlow<UiState<List<ChapterDoc>>> = repository.observeChapters(currentUserId)
        .toUiStateFlow("ابواب لوڈ کرنے میں خرابی")

    val questions: StateFlow<UiState<List<QuestionDoc>>> = repository.observeQuestions(currentUserId)
        .toUiStateFlow("اہم سوالات لوڈ کرنے میں خرابی")

    val mcqs: StateFlow<UiState<List<McqDoc>>> = repository.observeMcqs(currentUserId)
        .toUiStateFlow("ایم سی کیوز لوڈ کرنے میں خرابی")

    val pastPapers: StateFlow<UiState<List<PastPaperDoc>>> = repository.observePastPapers(currentUserId)
        .toUiStateFlow("سابقہ پرچہ جات لوڈ کرنے میں خرابی")

    val customTests: StateFlow<UiState<List<CustomTestDoc>>> = repository.observeCustomTests(currentUserId)
        .toUiStateFlow("آن لائن ٹیسٹ لوڈ کرنے میں خرابی")

    val announcements: StateFlow<UiState<List<AnnouncementDoc>>> = repository.observeAnnouncements(currentUserId)
        .toUiStateFlow("اعلانات لوڈ کرنے میں خرابی")

    private val _isAdmin = MutableStateFlow(false)
    val isAdmin: StateFlow<Boolean> = _isAdmin.asStateFlow()

    private val _selectedAcademicYear = MutableStateFlow(1)
    val selectedAcademicYear: StateFlow<Int> = _selectedAcademicYear.asStateFlow()

    private val _offlineItems = MutableStateFlow<List<OfflineSavedDoc>>(emptyList())
    val offlineItems: StateFlow<List<OfflineSavedDoc>> = _offlineItems.asStateFlow()

    private val _activeTest = MutableStateFlow<ActiveTestSession?>(null)
    val activeTest: StateFlow<ActiveTestSession?> = _activeTest.asStateFlow()

    private val _lastCompletedResult = MutableStateFlow<TestResultRecord?>(null)
    val lastCompletedResult: StateFlow<TestResultRecord?> = _lastCompletedResult.asStateFlow()

    private val _feedbackMessage = MutableStateFlow<String?>(null)
    val feedbackMessage: StateFlow<String?> = _feedbackMessage.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.ensureUserProfileExists(currentUserId)
            _isAdmin.value = repository.checkIsAdmin(currentUserId)
            refreshOfflineItems()
        }
    }

    fun selectAcademicYear(year: Int) {
        _selectedAcademicYear.value = year.coerceIn(1, 3)
    }

    fun clearFeedback() {
        _feedbackMessage.value = null
    }

    fun refreshOfflineItems() {
        viewModelScope.launch {
            _offlineItems.value = offlineManager.loadSavedItems()
        }
    }

    fun saveChapterOffline(chapter: ChapterDoc, subjectTitle: String) {
        viewModelScope.launch {
            try {
                offlineManager.saveChapterOffline(chapter, subjectTitle)
                refreshOfflineItems()
                _feedbackMessage.value = "باب اور پی ڈی ایف آف لائن محفوظ ہو گئے"
            } catch (e: Exception) {
                _feedbackMessage.value = e.localizedMessage ?: "آف لائن محفوظ کرنے میں خرابی"
            }
        }
    }

    fun savePastPaperOffline(paper: PastPaperDoc) {
        viewModelScope.launch {
            try {
                offlineManager.savePastPaperOffline(paper)
                refreshOfflineItems()
                _feedbackMessage.value = "سابقہ پرچہ اور پی ڈی ایف آف لائن محفوظ ہو گئے"
            } catch (e: Exception) {
                _feedbackMessage.value = e.localizedMessage ?: "آف لائن محفوظ کرنے میں خرابی"
            }
        }
    }

    fun deleteOfflineItem(id: String) {
        viewModelScope.launch {
            offlineManager.deleteOfflineItem(id)
            refreshOfflineItems()
            _feedbackMessage.value = "آف لائن فائل حذف کر دی گئی"
        }
    }

    fun toggleBookmark(
        itemId: String,
        itemType: String,
        titleUrdu: String,
        subjectName: String,
        year: Int,
        currentlyBookmarked: Boolean
    ) {
        viewModelScope.launch {
            val result = repository.toggleBookmark(
                userId = currentUserId,
                itemId = itemId,
                itemType = itemType,
                titleUrdu = titleUrdu,
                subjectName = subjectName,
                year = year,
                currentlyBookmarked = currentlyBookmarked
            )
            result.onSuccess {
                _feedbackMessage.value = if (currentlyBookmarked) "بک مارک ہٹا دیا گیا" else "بک مارک محفوظ ہو گیا"
            }.onFailure { err ->
                _feedbackMessage.value = err.localizedMessage ?: "بک مارک محفوظ نہیں ہو سکا"
            }
        }
    }

    fun updateProfile(
        fullName: String,
        rollNumber: String,
        academicYear: Int,
        darkTheme: Boolean,
        nastaliqFont: Boolean
    ) {
        viewModelScope.launch {
            val result = repository.updateUserProfile(
                userId = currentUserId,
                fullName = fullName,
                rollNumber = rollNumber,
                academicYear = academicYear,
                darkTheme = darkTheme,
                nastaliqFont = nastaliqFont
            )
            result.onSuccess {
                _selectedAcademicYear.value = academicYear
                _feedbackMessage.value = "پروفائل اور ترتیبات محفوظ ہو گئیں"
            }.onFailure { err ->
                _feedbackMessage.value = err.localizedMessage ?: "ترتیبات محفوظ کرنے میں ناکامی"
            }
        }
    }

    // --- Online Self-Test Engine ---

    fun startOnlineTest(
        testTitle: String,
        year: Int,
        subjectId: String,
        subjectName: String,
        chapterTitle: String,
        mcqsList: List<McqDoc>,
        durationMinutes: Int
    ) {
        if (mcqsList.isEmpty()) {
            _feedbackMessage.value = "اس انتخاب کے لیے کوئی کثیر الانتخابی سوال دستیاب نہیں ہے"
            return
        }
        timerJob?.cancel()
        _lastCompletedResult.value = null
        val totalSeconds = (durationMinutes.coerceIn(1, 180)) * 60
        _activeTest.value = ActiveTestSession(
            testTitle = testTitle,
            year = year,
            subjectId = subjectId,
            subjectName = subjectName,
            chapterTitle = chapterTitle,
            mcqs = mcqsList,
            selectedAnswers = emptyMap(),
            currentIndex = 0,
            totalDurationSeconds = totalSeconds,
            remainingSeconds = totalSeconds,
            isFinished = false
        )
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _activeTest.value ?: break
                if (current.isFinished) break
                val next = current.remainingSeconds - 1
                if (next <= 0) {
                    _activeTest.value = current.copy(remainingSeconds = 0)
                    submitActiveTest()
                    break
                } else {
                    _activeTest.value = current.copy(remainingSeconds = next)
                }
            }
        }
    }

    fun selectTestAnswer(mcqId: String, optionIndex: Int) {
        val current = _activeTest.value ?: return
        if (current.isFinished) return
        val updated = current.selectedAnswers.toMutableMap().apply { put(mcqId, optionIndex) }
        _activeTest.value = current.copy(selectedAnswers = updated)
    }

    fun navigateTestQuestion(index: Int) {
        val current = _activeTest.value ?: return
        if (index in current.mcqs.indices) {
            _activeTest.value = current.copy(currentIndex = index)
        }
    }

    fun cancelActiveTest() {
        timerJob?.cancel()
        _activeTest.value = null
    }

    fun submitActiveTest() {
        val session = _activeTest.value ?: return
        if (session.isFinished) return
        timerJob?.cancel()

        var correct = 0
        var incorrect = 0
        val wrongExplanations = mutableListOf<String>()

        session.mcqs.forEach { mcq ->
            val picked = session.selectedAnswers[mcq.id]
            if (picked == mcq.correctIndex) {
                correct++
            } else {
                incorrect++
                val correctOptionText = mcq.options.getOrNull(mcq.correctIndex) ?: ""
                val entry = "سوال: ${mcq.questionUrdu}\nدرست جواب: $correctOptionText\nوضاحت: ${mcq.explanationUrdu}"
                if (wrongExplanations.size < 50) {
                    wrongExplanations.add(entry.take(400))
                }
            }
        }

        val total = session.mcqs.size
        val pct = if (total > 0) (correct * 100) / total else 0
        val elapsed = (session.totalDurationSeconds - session.remainingSeconds).coerceAtLeast(1)

        val record = TestResultRecord(
            userId = currentUserId,
            testTitle = session.testTitle,
            year = session.year,
            subjectId = session.subjectId,
            subjectName = session.subjectName,
            chapterTitle = session.chapterTitle,
            totalQuestions = total,
            correctCount = correct,
            incorrectCount = incorrect,
            obtainedMarks = correct,
            percentage = pct,
            durationSeconds = elapsed,
            wrongExplanations = wrongExplanations
        )

        _activeTest.value = null
        _lastCompletedResult.value = record

        viewModelScope.launch {
            repository.saveTestResult(currentUserId, record)
                .onSuccess {
                    _feedbackMessage.value = "ٹیسٹ مکمل! نتیجہ آپ کے ریکارڈ میں محفوظ ہو گیا"
                }
                .onFailure { err ->
                    _feedbackMessage.value = err.localizedMessage ?: "نتیجہ محفوظ کرنے میں خرابی"
                }
        }
    }

    fun clearLastResult() {
        _lastCompletedResult.value = null
    }

    // --- Admin Actions ---

    fun adminAddAnnouncement(title: String, body: String, yearFilter: Int, important: Boolean) {
        viewModelScope.launch {
            repository.adminAddAnnouncement(title, body, yearFilter, if (important) "IMPORTANT" else "NORMAL")
                .onSuccess { _feedbackMessage.value = "اعلان شائع کر دیا گیا" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "اعلان محفوظ نہ ہو سکا" }
        }
    }

    fun adminAddSubject(
        year: Int,
        code: String,
        titleUrdu: String,
        titleEnglish: String,
        descriptionUrdu: String,
        bookSummaryUrdu: String,
        pdfUrl: String?
    ) {
        viewModelScope.launch {
            repository.adminAddSubject(year, code, titleUrdu, titleEnglish, descriptionUrdu, bookSummaryUrdu, pdfUrl)
                .onSuccess { _feedbackMessage.value = "نیا مضمون / کتاب شامل کر دی گئی" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "مضمون شامل کرنے میں خرابی" }
        }
    }

    fun adminAddChapter(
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
    ) {
        viewModelScope.launch {
            repository.adminAddChapter(
                subjectId, year, chapterNumber, titleUrdu, titleEnglish,
                explanationUrdu, formulasText, numericalsText, notesUrdu, pdfUrl
            )
                .onSuccess { _feedbackMessage.value = "نیا باب و نوٹس شامل کر دیے گئے" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "باب شامل کرنے میں خرابی" }
        }
    }

    fun adminAddQuestion(
        subjectId: String,
        chapterId: String,
        year: Int,
        questionType: String,
        questionUrdu: String,
        answerUrdu: String,
        marks: Int,
        frequentInPastPapers: Boolean
    ) {
        viewModelScope.launch {
            repository.adminAddQuestion(subjectId, chapterId, year, questionType, questionUrdu, answerUrdu, marks, frequentInPastPapers)
                .onSuccess { _feedbackMessage.value = "اہم سوال مع جواب شامل کر دیا گیا" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "سوال شامل کرنے میں خرابی" }
        }
    }

    fun adminAddMcq(
        subjectId: String,
        chapterId: String,
        year: Int,
        questionUrdu: String,
        options: List<String>,
        correctIndex: Int,
        explanationUrdu: String
    ) {
        viewModelScope.launch {
            repository.adminAddMcq(subjectId, chapterId, year, questionUrdu, options, correctIndex, explanationUrdu)
                .onSuccess { _feedbackMessage.value = "نیا ایم سی کیو شامل کر دیا گیا" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "ایم سی کیو شامل کرنے میں خرابی" }
        }
    }

    fun adminAddPastPaper(
        subjectId: String,
        subjectNameUrdu: String,
        year: Int,
        examYear: Int,
        sessionUrdu: String,
        titleUrdu: String,
        questionsUrdu: String,
        solutionsUrdu: String,
        pdfUrl: String?
    ) {
        viewModelScope.launch {
            repository.adminAddPastPaper(subjectId, subjectNameUrdu, year, examYear, sessionUrdu, titleUrdu, questionsUrdu, solutionsUrdu, pdfUrl)
                .onSuccess { _feedbackMessage.value = "سابقہ پرچہ شائع کر دیا گیا" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "پرچہ شامل کرنے میں خرابی" }
        }
    }

    fun adminAddCustomTest(
        year: Int,
        subjectId: String,
        subjectNameUrdu: String,
        titleUrdu: String,
        instructionsUrdu: String,
        durationMinutes: Int,
        mcqIds: List<String>
    ) {
        viewModelScope.launch {
            repository.adminAddCustomTest(year, subjectId, subjectNameUrdu, titleUrdu, instructionsUrdu, durationMinutes, mcqIds)
                .onSuccess { _feedbackMessage.value = "نیا آن لائن ٹیسٹ شائع کر دیا گیا" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "ٹیسٹ شائع کرنے میں خرابی" }
        }
    }

    fun adminSyncCurriculumSeed() {
        viewModelScope.launch {
            repository.adminSyncCurriculumSeedToCloud()
                .onSuccess { _feedbackMessage.value = "بنیادی نصاب کلاؤڈ فائراسٹور پر اپلوڈ ہو گیا" }
                .onFailure { _feedbackMessage.value = it.localizedMessage ?: "کلاؤڈ سنک ناکام رہا" }
        }
    }

    private fun <T> Flow<T>.toUiStateFlow(fallbackError: String): StateFlow<UiState<T>> {
        return this
            .map<T, UiState<T>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, fallbackError, rootError)
                emit(UiState.Error(rootError.localizedMessage ?: fallbackError))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
