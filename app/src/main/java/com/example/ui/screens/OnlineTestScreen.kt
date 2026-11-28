package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterDoc
import com.example.data.model.CustomTestDoc
import com.example.data.model.McqDoc
import com.example.data.model.SubjectDoc
import com.example.data.model.TestResultRecord
import com.example.data.seed.CurriculumSeedRegistry
import com.example.ui.components.AcademicYearSelector
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldBright
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SuccessGreen
import com.example.ui.viewmodel.ActiveTestSession

@Composable
fun OnlineTestScreen(
    selectedYear: Int,
    subjects: List<SubjectDoc>,
    chapters: List<ChapterDoc>,
    mcqs: List<McqDoc>,
    customTests: List<CustomTestDoc>,
    activeTest: ActiveTestSession?,
    lastResult: TestResultRecord?,
    onYearSelected: (Int) -> Unit,
    onStartTest: (String, Int, String, String, String, List<McqDoc>, Int) -> Unit,
    onSelectAnswer: (String, Int) -> Unit,
    onNavigateQuestion: (Int) -> Unit,
    onSubmitTest: () -> Unit,
    onCancelTest: () -> Unit,
    onClearResult: () -> Unit,
    onOpenHistory: () -> Unit
) {
    if (activeTest != null) {
        ActiveTestRunner(
            session = activeTest,
            onSelectAnswer = onSelectAnswer,
            onNavigateQuestion = onNavigateQuestion,
            onSubmitTest = onSubmitTest,
            onCancelTest = onCancelTest
        )
        return
    }

    if (lastResult != null) {
        TestSummaryResultView(
            result = lastResult,
            onDone = onClearResult,
            onOpenHistory = onOpenHistory
        )
        return
    }

    var selectedSubjectId by remember(selectedYear) { mutableStateOf<String?>(null) }
    var selectedChapterId by remember(selectedYear, selectedSubjectId) { mutableStateOf<String?>(null) }
    var questionCount by remember { mutableIntStateOf(5) }
    var durationMinutes by remember { mutableIntStateOf(10) }

    val yearSubjects = subjects.filter { it.year == selectedYear }
    val availableChapters = chapters.filter {
        it.year == selectedYear && (selectedSubjectId == null || it.subjectId == selectedSubjectId)
    }
    val matchingMcqs = mcqs.filter {
        it.year == selectedYear &&
            (selectedSubjectId == null || it.subjectId == selectedSubjectId) &&
            (selectedChapterId == null || it.chapterId == selectedChapterId)
    }
    val officialTests = customTests.filter { it.year == selectedYear }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "آن لائن سیلف ٹیسٹ سسٹم",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(Modifier.height(10.dp))
            AcademicYearSelector(selectedYear = selectedYear, onYearSelected = onYearSelected)
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "اپنا ٹیسٹ خود ترتیب دیں",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text("مضمون منتخب کریں:", style = MaterialTheme.typography.labelLarge)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedSubjectId == null,
                            onClick = { selectedSubjectId = null; selectedChapterId = null },
                            label = { Text("تمام مضامین") }
                        )
                        yearSubjects.forEach { subj ->
                            FilterChip(
                                selected = selectedSubjectId == subj.id,
                                onClick = { selectedSubjectId = subj.id; selectedChapterId = null },
                                label = { Text(subj.titleUrdu) }
                            )
                        }
                    }

                    if (availableChapters.isNotEmpty()) {
                        Text("باب منتخب کریں:", style = MaterialTheme.typography.labelLarge)
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedChapterId == null,
                                onClick = { selectedChapterId = null },
                                label = { Text("تمام ابواب") }
                            )
                            availableChapters.forEach { ch ->
                                FilterChip(
                                    selected = selectedChapterId == ch.id,
                                    onClick = { selectedChapterId = ch.id },
                                    label = { Text("باب ${ch.chapterNumber}: ${ch.titleUrdu}") }
                                )
                            }
                        }
                    }

                    Text("سوالات کی تعداد:", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(5, 10, 15, 20).forEach { count ->
                            FilterChip(
                                selected = questionCount == count,
                                onClick = { questionCount = count },
                                label = { Text("$count سوالات") }
                            )
                        }
                    }

                    Text("ٹیسٹ کا دورانیہ:", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(5, 10, 15, 30).forEach { mins ->
                            FilterChip(
                                selected = durationMinutes == mins,
                                onClick = { durationMinutes = mins },
                                label = { Text("$mins منٹ") }
                            )
                        }
                    }

                    Text(
                        text = "دستیاب سوالات: ${matchingMcqs.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.tertiary
                    )

                    Button(
                        onClick = {
                            val chosen = matchingMcqs.shuffled().take(questionCount)
                            val subjName = yearSubjects.firstOrNull { it.id == selectedSubjectId }?.titleUrdu
                                ?: "${CurriculumSeedRegistry.yearTitleUrdu(selectedYear)} جامع ٹیسٹ"
                            val chName = availableChapters.firstOrNull { it.id == selectedChapterId }?.titleUrdu ?: "تمام ابواب"
                            onStartTest(
                                "سیلف ٹیسٹ — $subjName",
                                selectedYear,
                                selectedSubjectId ?: "all",
                                subjName,
                                chName,
                                chosen,
                                durationMinutes
                            )
                        },
                        enabled = matchingMcqs.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyDeep, contentColor = Color.White),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("start_custom_test_button")
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = GoldBright)
                        Spacer(Modifier.width(8.dp))
                        Text("آن لائن ٹیسٹ شروع کریں", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        if (officialTests.isNotEmpty()) {
            item {
                Text(
                    text = "کالج کے شائع کردہ ماڈل ٹیسٹ",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            items(officialTests, key = { it.id }) { test ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(test.titleUrdu, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(test.instructionsUrdu, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            text = "${test.questionCount} سوالات • ${test.durationMinutes} منٹ",
                            style = MaterialTheme.typography.labelLarge,
                            color = RoyalBlue
                        )
                        Button(
                            onClick = {
                                val pool = mcqs.filter { it.id in test.mcqIds }
                                    .ifEmpty { mcqs.filter { it.year == test.year }.take(test.questionCount) }
                                onStartTest(
                                    test.titleUrdu,
                                    test.year,
                                    test.subjectId,
                                    test.subjectNameUrdu,
                                    "ماڈل ٹیسٹ",
                                    pool,
                                    test.durationMinutes
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDeep)
                        ) {
                            Text("ماڈل ٹیسٹ دیں", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveTestRunner(
    session: ActiveTestSession,
    onSelectAnswer: (String, Int) -> Unit,
    onNavigateQuestion: (Int) -> Unit,
    onSubmitTest: () -> Unit,
    onCancelTest: () -> Unit
) {
    val mcq = session.mcqs[session.currentIndex]
    val mins = session.remainingSeconds / 60
    val secs = session.remainingSeconds % 60
    val timerText = "%02d:%02d".format(mins, secs)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = NavyDeep),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(session.testTitle, style = MaterialTheme.typography.titleSmall, color = Color.White)
                    Text(
                        text = "سوال ${session.currentIndex + 1} از ${session.mcqs.size}",
                        style = MaterialTheme.typography.bodySmall,
                        color = GoldBright
                    )
                }
                Row(
                    modifier = Modifier
                        .background(GoldAccent, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Timer, contentDescription = "باقی وقت", tint = NavyDeep, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = timerText,
                        fontFamily = PlusJakartaSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = NavyDeep
                    )
                }
            }
        }

        LinearProgressIndicator(
            progress = { (session.currentIndex + 1).toFloat() / session.mcqs.size.toFloat() },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            session.mcqs.forEachIndexed { idx, item ->
                val answered = session.selectedAnswers.containsKey(item.id)
                val isCurrent = idx == session.currentIndex
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                isCurrent -> NavyDeep
                                answered -> SuccessGreen
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                        .clickable { onNavigateQuestion(idx) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${idx + 1}",
                        color = if (isCurrent || answered) Color.White else MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = mcq.questionUrdu,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                val selected = session.selectedAnswers[mcq.id]
                mcq.options.forEachIndexed { idx, opt ->
                    val active = selected == idx
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) RoyalBlue.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                            .border(
                                width = if (active) 1.5.dp else 0.dp,
                                color = if (active) RoyalBlue else Color.Transparent,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { onSelectAnswer(mcq.id, idx) }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(opt, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                        if (active) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "منتخب", tint = RoyalBlue)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (session.currentIndex > 0) {
                OutlinedButton(
                    onClick = { onNavigateQuestion(session.currentIndex - 1) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("پچھلا سوال")
                }
            }
            if (session.currentIndex < session.mcqs.lastIndex) {
                Button(
                    onClick = { onNavigateQuestion(session.currentIndex + 1) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("اگلا سوال")
                }
            } else {
                Button(
                    onClick = onSubmitTest,
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen, contentColor = Color.White),
                    modifier = Modifier.weight(1f).testTag("submit_test_button")
                ) {
                    Text("ٹیسٹ جمع کرائیں")
                }
            }
        }

        OutlinedButton(
            onClick = onCancelTest,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ٹیسٹ منسوخ کریں", color = ErrorRed)
        }
    }
}

@Composable
private fun TestSummaryResultView(
    result: TestResultRecord,
    onDone: () -> Unit,
    onOpenHistory: () -> Unit
) {
    val gradeUrdu = when {
        result.percentage >= 80 -> "ممتاز (A+)"
        result.percentage >= 65 -> "بہت اچھا (B)"
        result.percentage >= 50 -> "کامیاب (C)"
        else -> "مزید محنت درکار ہے"
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = NavyDeep),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("آن لائن ٹیسٹ کا نتیجہ", style = MaterialTheme.typography.headlineMedium, color = GoldBright)
                    Text(result.testTitle, style = MaterialTheme.typography.titleMedium, color = Color.White)
                    Spacer(Modifier.height(4.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("کل سوالات: ${result.totalQuestions}", color = Color.White)
                        Text("درست: ${result.correctCount}", color = Color(0xFF86EFAC))
                        Text("غلط: ${result.incorrectCount}", color = Color(0xFFFCA5A5))
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("حاصل کردہ نمبر: ${result.obtainedMarks}/${result.totalQuestions}", color = GoldBright)
                        Text("فیصد: ${result.percentage}%", color = GoldBright, fontWeight = FontWeight.Bold)
                    }
                    Text("درجہ: $gradeUrdu", style = MaterialTheme.typography.titleSmall, color = Color.White)
                }
            }
        }

        if (result.wrongExplanations.isNotEmpty()) {
            item {
                Text(
                    text = "غلط جوابات کی اردو وضاحت",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
            }
            items(result.wrongExplanations) { exp ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Text(exp, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
                }
            }
        } else {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFDCFCE7))) {
                    Text(
                        text = "ماشاءاللہ! آپ کے تمام جوابات درست ہیں۔",
                        color = Color(0xFF14532D),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = onDone, modifier = Modifier.weight(1f)) {
                    Text("نیا ٹیسٹ دیں")
                }
                OutlinedButton(onClick = onOpenHistory, modifier = Modifier.weight(1f)) {
                    Text("مکمل ریکارڈ دیکھیں")
                }
            }
        }
    }
}
