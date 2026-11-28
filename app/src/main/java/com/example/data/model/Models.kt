package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val fullName: String = "",
    val rollNumber: String = "",
    val academicYear: Int = 1,
    val photoUrl: String? = null,
    val darkTheme: Boolean = false,
    val nastaliqFont: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class BookmarkItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemId: String = "",
    val itemType: String = "MCQ", // MCQ, QUESTION, CHAPTER
    val titleUrdu: String = "",
    val subjectName: String = "",
    val year: Int = 1,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TestResultRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val testTitle: String = "",
    val year: Int = 1,
    val subjectId: String = "",
    val subjectName: String = "",
    val chapterTitle: String = "",
    val totalQuestions: Int = 0,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val obtainedMarks: Int = 0,
    val percentage: Int = 0,
    val durationSeconds: Int = 0,
    val wrongExplanations: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SubjectDoc(
    @DocumentId val id: String = "",
    val year: Int = 1,
    val code: String = "",
    val titleUrdu: String = "",
    val titleEnglish: String = "",
    val descriptionUrdu: String = "",
    val bookSummaryUrdu: String = "",
    val pdfUrl: String? = null,
    val orderIndex: Int = 0,
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChapterDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val year: Int = 1,
    val chapterNumber: Int = 1,
    val titleUrdu: String = "",
    val titleEnglish: String = "",
    val explanationUrdu: String = "",
    val definitionsUrdu: String = "",
    val formulasText: String = "",
    val numericalsText: String = "",
    val practicalDiagramType: String = "OHM_CIRCUIT",
    val practicalExplanationUrdu: String = "",
    val summaryUrdu: String = "",
    val notesUrdu: String = "",
    val pdfUrl: String? = null,
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class QuestionDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val year: Int = 1,
    val questionType: String = "SHORT", // SHORT, LONG, NUMERICAL
    val questionUrdu: String = "",
    val answerUrdu: String = "",
    val important: Boolean = true,
    val frequentInPastPapers: Boolean = false,
    val marks: Int = 2,
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class McqDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val year: Int = 1,
    val questionUrdu: String = "",
    val options: List<String> = listOf("", "", "", ""),
    val correctIndex: Int = 0,
    val explanationUrdu: String = "",
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class PastPaperDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val subjectNameUrdu: String = "",
    val year: Int = 1,
    val examYear: Int = 2024,
    val sessionUrdu: String = "سالانہ",
    val titleUrdu: String = "",
    val questionsUrdu: String = "",
    val solutionsUrdu: String = "",
    val pdfUrl: String? = null,
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomTestDoc(
    @DocumentId val id: String = "",
    val year: Int = 1,
    val subjectId: String = "",
    val subjectNameUrdu: String = "",
    val titleUrdu: String = "",
    val instructionsUrdu: String = "",
    val durationMinutes: Int = 15,
    val questionCount: Int = 10,
    val mcqIds: List<String> = emptyList(),
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AnnouncementDoc(
    @DocumentId val id: String = "",
    val titleUrdu: String = "",
    val bodyUrdu: String = "",
    val yearFilter: Int = 0, // 0 = all years, 1..3 = specific year
    val priority: String = "NORMAL", // NORMAL, IMPORTANT
    val published: Boolean = true,
    val authorId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class OfflineSavedDoc(
    val id: String = "",
    val docType: String = "CHAPTER", // CHAPTER, PAST_PAPER
    val titleUrdu: String = "",
    val subtitleUrdu: String = "",
    val year: Int = 1,
    val bodyText: String = "",
    val pdfFilePath: String = "",
    val savedAtMillis: Long = 0L
)
