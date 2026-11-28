package com.example.data.seed

import com.example.data.model.AnnouncementDoc
import com.example.data.model.ChapterDoc
import com.example.data.model.CustomTestDoc
import com.example.data.model.McqDoc
import com.example.data.model.PastPaperDoc
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc

object CurriculumSeedRegistry {
    val allSubjects: List<SubjectDoc> =
        CurriculumYear1Seed.subjects + CurriculumYear2Seed.subjects + CurriculumYear3Seed.subjects

    val allChapters: List<ChapterDoc> =
        CurriculumYear1Seed.chapters + CurriculumYear2Seed.chapters + CurriculumYear3Seed.chapters

    val allQuestions: List<QuestionDoc> =
        CurriculumYear1Seed.questions + CurriculumYear2Seed.questions + CurriculumYear3Seed.questions

    val allMcqs: List<McqDoc> =
        CurriculumYear1Seed.mcqs + CurriculumYear2Seed.mcqs + CurriculumYear3Seed.mcqs

    val allPastPapers: List<PastPaperDoc> =
        CurriculumYear1Seed.pastPapers + CurriculumYear2Seed.pastPapers + CurriculumYear3Seed.pastPapers

    val allCustomTests: List<CustomTestDoc> = CurriculumYear3Seed.customTests

    val allAnnouncements: List<AnnouncementDoc> = CurriculumYear3Seed.announcements

    fun yearTitleUrdu(year: Int): String = when (year) {
        1 -> "سالِ اول (1st Year)"
        2 -> "سالِ دوم (2nd Year)"
        3 -> "سالِ سوم (3rd Year)"
        else -> "تمام سال"
    }
}
