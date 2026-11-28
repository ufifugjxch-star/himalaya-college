package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterDoc
import com.example.data.model.McqDoc
import com.example.data.model.SubjectDoc
import com.example.ui.components.AcademicYearSelector
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep

@Composable
fun AdminPanelScreen(
    isAdmin: Boolean,
    subjects: List<SubjectDoc>,
    chapters: List<ChapterDoc>,
    mcqs: List<McqDoc>,
    onSyncSeed: () -> Unit,
    onAddAnnouncement: (String, String, Int, Boolean) -> Unit,
    onAddSubject: (Int, String, String, String, String, String, String?) -> Unit,
    onAddChapter: (String, Int, Int, String, String, String, String, String, String, String?) -> Unit,
    onAddQuestion: (String, String, Int, String, String, String, Int, Boolean) -> Unit,
    onAddMcq: (String, String, Int, String, List<String>, Int, String) -> Unit,
    onAddPastPaper: (String, String, Int, Int, String, String, String, String, String?) -> Unit,
    onAddCustomTest: (Int, String, String, String, String, Int, List<String>) -> Unit
) {
    if (!isAdmin) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "ایڈمن پینل تک رسائی محدود ہے",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "نصاب، کتب، ایم سی کیوز اور اعلانات صرف مجاز کالج ایڈمنسٹریٹر ہی شامل یا تبدیل کر سکتے ہیں۔",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("اعلان", "کتاب / مضمون", "باب و نوٹس", "اہم سوال", "ایم سی کیو", "سابقہ پرچہ", "آن لائن ٹیسٹ")

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = NavyDeep),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("ہمالیا کالج ایڈمن پینل", style = MaterialTheme.typography.titleLarge, color = GoldAccent)
                Text(
                    text = "ایپ کی نئی اپڈیٹ جاری کیے بغیر براہِ راست کلاؤڈ فائراسٹور میں مواد شامل کریں۔",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
                Button(
                    onClick = onSyncSeed,
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDeep),
                    modifier = Modifier.testTag("admin_sync_seed_button")
                ) {
                    Icon(Icons.Default.CloudUpload, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("بنیادی نصاب کلاؤڈ پر اپلوڈ کریں", fontWeight = FontWeight.Bold)
                }
            }
        }

        ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
            tabs.forEachIndexed { idx, label ->
                Tab(selected = selectedTab == idx, onClick = { selectedTab = idx }, text = { Text(label) })
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                0 -> AnnouncementAdminForm(onAddAnnouncement)
                1 -> SubjectAdminForm(onAddSubject)
                2 -> ChapterAdminForm(subjects, onAddChapter)
                3 -> QuestionAdminForm(subjects, chapters, onAddQuestion)
                4 -> McqAdminForm(subjects, chapters, onAddMcq)
                5 -> PastPaperAdminForm(subjects, onAddPastPaper)
                6 -> CustomTestAdminForm(subjects, mcqs, onAddCustomTest)
            }
        }
    }
}

@Composable
private fun AnnouncementAdminForm(onSubmit: (String, String, Int, Boolean) -> Unit) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var yearFilter by remember { mutableIntStateOf(0) }
    var important by remember { mutableStateOf(true) }

    Text("نیا کالج اعلان شائع کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("اعلان کا عنوان (اردو)") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = body, onValueChange = { body = it }, label = { Text("تفصیلی پیغام") }, minLines = 3, modifier = Modifier.fillMaxWidth())
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf(0 to "تمام سال", 1 to "سال اول", 2 to "سال دوم", 3 to "سال سوم").forEach { (y, lbl) ->
            FilterChip(selected = yearFilter == y, onClick = { yearFilter = y }, label = { Text(lbl) })
        }
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = important, onCheckedChange = { important = it })
        Text("اہم اعلان کے طور پر نمایاں کریں")
    }
    Button(
        onClick = {
            if (title.isNotBlank() && body.isNotBlank()) {
                onSubmit(title, body, yearFilter, important)
                title = ""; body = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("اعلان شائع کریں") }
}

@Composable
private fun SubjectAdminForm(onSubmit: (Int, String, String, String, String, String, String?) -> Unit) {
    var year by remember { mutableIntStateOf(1) }
    var code by remember { mutableStateOf("") }
    var titleUrdu by remember { mutableStateOf("") }
    var titleEnglish by remember { mutableStateOf("") }
    var descUrdu by remember { mutableStateOf("") }
    var summaryUrdu by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    Text("نیا مضمون / اردو کتاب شامل کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    AcademicYearSelector(selectedYear = year, onYearSelected = { year = it })
    OutlinedTextField(value = code, onValueChange = { code = it }, label = { Text("کورس کوڈ (مثلاً ET-115)") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = titleUrdu, onValueChange = { titleUrdu = it }, label = { Text("مضمون کا اردو نام") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = titleEnglish, onValueChange = { titleEnglish = it }, label = { Text("English Title") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = descUrdu, onValueChange = { descUrdu = it }, label = { Text("مختصر تعارف") }, minLines = 2, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = summaryUrdu, onValueChange = { summaryUrdu = it }, label = { Text("کتاب کا مکمل خلاصہ") }, minLines = 3, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = pdfUrl, onValueChange = { pdfUrl = it }, label = { Text("پی ڈی ایف لنک (اختیاری)") }, modifier = Modifier.fillMaxWidth())
    Button(
        onClick = {
            if (code.isNotBlank() && titleUrdu.isNotBlank() && titleEnglish.isNotBlank() && descUrdu.isNotBlank()) {
                onSubmit(year, code, titleUrdu, titleEnglish, descUrdu, summaryUrdu, pdfUrl.ifBlank { null })
                code = ""; titleUrdu = ""; titleEnglish = ""; descUrdu = ""; summaryUrdu = ""; pdfUrl = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("کتاب / مضمون شائع کریں") }
}

@Composable
private fun ChapterAdminForm(
    subjects: List<SubjectDoc>,
    onSubmit: (String, Int, Int, String, String, String, String, String, String, String?) -> Unit
) {
    var year by remember { mutableIntStateOf(1) }
    val yearSubjects = subjects.filter { it.year == year }
    var selectedSubjectId by remember(year, subjects) { mutableStateOf(yearSubjects.firstOrNull()?.id ?: "") }
    var chapterNum by remember { mutableStateOf("1") }
    var titleUrdu by remember { mutableStateOf("") }
    var titleEnglish by remember { mutableStateOf("") }
    var explanationUrdu by remember { mutableStateOf("") }
    var formulas by remember { mutableStateOf("") }
    var numericals by remember { mutableStateOf("") }
    var notesUrdu by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    Text("نیا باب اور اردو نوٹس شامل کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    AcademicYearSelector(selectedYear = year, onYearSelected = { year = it })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        yearSubjects.forEach { s ->
            FilterChip(selected = selectedSubjectId == s.id, onClick = { selectedSubjectId = s.id }, label = { Text(s.titleUrdu) })
        }
    }
    OutlinedTextField(value = chapterNum, onValueChange = { chapterNum = it }, label = { Text("باب نمبر") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = titleUrdu, onValueChange = { titleUrdu = it }, label = { Text("باب کا اردو عنوان") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = titleEnglish, onValueChange = { titleEnglish = it }, label = { Text("English Chapter Title") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = explanationUrdu, onValueChange = { explanationUrdu = it }, label = { Text("تفصیلی اردو وضاحت") }, minLines = 3, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = formulas, onValueChange = { formulas = it }, label = { Text("برقی فارمولے") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = numericals, onValueChange = { numericals = it }, label = { Text("حل شدہ حسابی سوالات") }, minLines = 2, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = notesUrdu, onValueChange = { notesUrdu = it }, label = { Text("مطالعہ نوٹس") }, minLines = 2, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = pdfUrl, onValueChange = { pdfUrl = it }, label = { Text("پی ڈی ایف لنک (اختیاری)") }, modifier = Modifier.fillMaxWidth())
    Button(
        onClick = {
            if (selectedSubjectId.isNotBlank() && titleUrdu.isNotBlank() && titleEnglish.isNotBlank() && explanationUrdu.isNotBlank()) {
                onSubmit(
                    selectedSubjectId, year, chapterNum.toIntOrNull() ?: 1,
                    titleUrdu, titleEnglish, explanationUrdu, formulas, numericals, notesUrdu, pdfUrl.ifBlank { null }
                )
                titleUrdu = ""; titleEnglish = ""; explanationUrdu = ""; formulas = ""; numericals = ""; notesUrdu = ""; pdfUrl = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("باب شائع کریں") }
}

@Composable
private fun QuestionAdminForm(
    subjects: List<SubjectDoc>,
    chapters: List<ChapterDoc>,
    onSubmit: (String, String, Int, String, String, String, Int, Boolean) -> Unit
) {
    var year by remember { mutableIntStateOf(1) }
    val yearSubjects = subjects.filter { it.year == year }
    var selectedSubjectId by remember(year, subjects) { mutableStateOf(yearSubjects.firstOrNull()?.id ?: "") }
    val subChapters = chapters.filter { it.subjectId == selectedSubjectId }
    var selectedChapterId by remember(selectedSubjectId, chapters) { mutableStateOf(subChapters.firstOrNull()?.id ?: "ch_general") }
    var qType by remember { mutableStateOf("SHORT") }
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var marks by remember { mutableStateOf("2") }
    var frequent by remember { mutableStateOf(true) }

    Text("اہم سوال مع اردو جواب شامل کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    AcademicYearSelector(selectedYear = year, onYearSelected = { year = it })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        yearSubjects.forEach { s ->
            FilterChip(selected = selectedSubjectId == s.id, onClick = { selectedSubjectId = s.id }, label = { Text(s.titleUrdu) })
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("SHORT" to "مختصر", "LONG" to "تفصیلی", "NUMERICAL" to "حسابی").forEach { (k, lbl) ->
            FilterChip(selected = qType == k, onClick = { qType = k }, label = { Text(lbl) })
        }
    }
    OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("سوال (اردو)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = answer, onValueChange = { answer = it }, label = { Text("مکمل اردو جواب") }, minLines = 3, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = marks, onValueChange = { marks = it }, label = { Text("نمبر (Marks)") }, modifier = Modifier.fillMaxWidth())
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = frequent, onCheckedChange = { frequent = it })
        Text("سابقہ پرچہ جات میں بار بار آنے والا")
    }
    Button(
        onClick = {
            if (selectedSubjectId.isNotBlank() && question.isNotBlank() && answer.isNotBlank()) {
                onSubmit(selectedSubjectId, selectedChapterId, year, qType, question, answer, marks.toIntOrNull() ?: 2, frequent)
                question = ""; answer = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("سوال محفوظ کریں") }
}

@Composable
private fun McqAdminForm(
    subjects: List<SubjectDoc>,
    chapters: List<ChapterDoc>,
    onSubmit: (String, String, Int, String, List<String>, Int, String) -> Unit
) {
    var year by remember { mutableIntStateOf(1) }
    val yearSubjects = subjects.filter { it.year == year }
    var selectedSubjectId by remember(year, subjects) { mutableStateOf(yearSubjects.firstOrNull()?.id ?: "") }
    val subChapters = chapters.filter { it.subjectId == selectedSubjectId }
    var selectedChapterId by remember(selectedSubjectId, chapters) { mutableStateOf(subChapters.firstOrNull()?.id ?: "ch_general") }
    var question by remember { mutableStateOf("") }
    var opt0 by remember { mutableStateOf("") }
    var opt1 by remember { mutableStateOf("") }
    var opt2 by remember { mutableStateOf("") }
    var opt3 by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var explanation by remember { mutableStateOf("") }

    Text("نیا اردو ایم سی کیو شامل کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    AcademicYearSelector(selectedYear = year, onYearSelected = { year = it })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        yearSubjects.forEach { s ->
            FilterChip(selected = selectedSubjectId == s.id, onClick = { selectedSubjectId = s.id }, label = { Text(s.titleUrdu) })
        }
    }
    OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("سوال") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = opt0, onValueChange = { opt0 = it }, label = { Text("آپشن 1") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = opt1, onValueChange = { opt1 = it }, label = { Text("آپشن 2") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = opt2, onValueChange = { opt2 = it }, label = { Text("آپشن 3") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = opt3, onValueChange = { opt3 = it }, label = { Text("آپشن 4") }, modifier = Modifier.fillMaxWidth())
    Text("درست آپشن منتخب کریں:", style = MaterialTheme.typography.labelLarge)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        (0..3).forEach { i ->
            FilterChip(selected = correctIdx == i, onClick = { correctIdx = i }, label = { Text("آپشن ${i + 1}") })
        }
    }
    OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("اردو وضاحت") }, minLines = 2, modifier = Modifier.fillMaxWidth())
    Button(
        onClick = {
            val opts = listOf(opt0, opt1, opt2, opt3)
            if (selectedSubjectId.isNotBlank() && question.isNotBlank() && opts.all { it.isNotBlank() } && explanation.isNotBlank()) {
                onSubmit(selectedSubjectId, selectedChapterId, year, question, opts, correctIdx, explanation)
                question = ""; opt0 = ""; opt1 = ""; opt2 = ""; opt3 = ""; explanation = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("ایم سی کیو محفوظ کریں") }
}

@Composable
private fun PastPaperAdminForm(
    subjects: List<SubjectDoc>,
    onSubmit: (String, String, Int, Int, String, String, String, String, String?) -> Unit
) {
    var year by remember { mutableIntStateOf(1) }
    val yearSubjects = subjects.filter { it.year == year }
    var selectedSubject by remember(year, subjects) { mutableStateOf(yearSubjects.firstOrNull()) }
    var examYear by remember { mutableStateOf("2025") }
    var session by remember { mutableStateOf("سالانہ امتحان") }
    var title by remember { mutableStateOf("") }
    var questions by remember { mutableStateOf("") }
    var solutions by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    Text("سابقہ امتحانی پرچہ شامل کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    AcademicYearSelector(selectedYear = year, onYearSelected = { year = it })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        yearSubjects.forEach { s ->
            FilterChip(selected = selectedSubject?.id == s.id, onClick = { selectedSubject = s }, label = { Text(s.titleUrdu) })
        }
    }
    OutlinedTextField(value = examYear, onValueChange = { examYear = it }, label = { Text("امتحانی سال (مثلاً 2025)") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = session, onValueChange = { session = it }, label = { Text("سیشن (سالانہ / ضمنی)") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("پرچے کا عنوان") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = questions, onValueChange = { questions = it }, label = { Text("سوالات") }, minLines = 3, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = solutions, onValueChange = { solutions = it }, label = { Text("اردو حل") }, minLines = 3, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = pdfUrl, onValueChange = { pdfUrl = it }, label = { Text("پی ڈی ایف لنک (اختیاری)") }, modifier = Modifier.fillMaxWidth())
    Button(
        onClick = {
            val subj = selectedSubject
            if (subj != null && title.isNotBlank() && questions.isNotBlank()) {
                onSubmit(subj.id, subj.titleUrdu, year, examYear.toIntOrNull() ?: 2025, session, title, questions, solutions, pdfUrl.ifBlank { null })
                title = ""; questions = ""; solutions = ""; pdfUrl = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("سابقہ پرچہ شائع کریں") }
}

@Composable
private fun CustomTestAdminForm(
    subjects: List<SubjectDoc>,
    mcqs: List<McqDoc>,
    onSubmit: (Int, String, String, String, String, Int, List<String>) -> Unit
) {
    var year by remember { mutableIntStateOf(1) }
    val yearSubjects = subjects.filter { it.year == year }
    var selectedSubject by remember(year, subjects) { mutableStateOf(yearSubjects.firstOrNull()) }
    var title by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("ہر سوال کے 4 جوابات ہیں، مقررہ وقت میں مکمل کریں۔") }
    var duration by remember { mutableStateOf("15") }

    Text("نیا سرکاری آن لائن ٹیسٹ شائع کریں", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    AcademicYearSelector(selectedYear = year, onYearSelected = { year = it })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        yearSubjects.forEach { s ->
            FilterChip(selected = selectedSubject?.id == s.id, onClick = { selectedSubject = s }, label = { Text(s.titleUrdu) })
        }
    }
    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("ٹیسٹ کا عنوان") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = instructions, onValueChange = { instructions = it }, label = { Text("ہدایات") }, minLines = 2, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("دورانیہ (منٹ)") }, modifier = Modifier.fillMaxWidth())
    Button(
        onClick = {
            val subj = selectedSubject
            val poolIds = mcqs.filter { it.year == year && (subj == null || it.subjectId == subj.id) }.map { it.id }.ifEmpty {
                mcqs.filter { it.year == year }.map { it.id }
            }
            if (subj != null && title.isNotBlank() && poolIds.isNotEmpty()) {
                onSubmit(year, subj.id, subj.titleUrdu, title, instructions, duration.toIntOrNull() ?: 15, poolIds)
                title = ""
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text("آن لائن ٹیسٹ شائع کریں") }
}
