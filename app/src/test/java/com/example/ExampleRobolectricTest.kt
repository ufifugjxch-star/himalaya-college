package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.seed.CurriculumSeedRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("ہمالیا الیکٹریکل", appName)
    }

    @Test
    fun `curriculum seed covers all three academic years with valid MCQs`() {
        for (year in 1..3) {
            assertTrue(CurriculumSeedRegistry.allSubjects.any { it.year == year })
            assertTrue(CurriculumSeedRegistry.allChapters.any { it.year == year })
            assertTrue(CurriculumSeedRegistry.allQuestions.any { it.year == year })
            assertTrue(CurriculumSeedRegistry.allMcqs.any { it.year == year })
            assertTrue(CurriculumSeedRegistry.allPastPapers.any { it.year == year })
        }
        CurriculumSeedRegistry.allMcqs.forEach { mcq ->
            assertEquals(4, mcq.options.size)
            assertTrue(mcq.correctIndex in 0..3)
            assertTrue(mcq.explanationUrdu.isNotBlank())
        }
    }
}
