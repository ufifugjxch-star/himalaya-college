package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterDoc
import com.example.data.model.OfflineSavedDoc
import com.example.data.model.SubjectDoc
import com.example.ui.components.AcademicYearSelector
import com.example.ui.components.ElectricalDiagramCard
import com.example.ui.components.FormulaBox
import com.example.ui.components.PdfViewerDialog
import com.example.ui.components.UrduEmptyState
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep

@Composable
fun BooksLibraryScreen(
    selectedYear: Int,
    subjects: List<SubjectDoc>,
    chapters: List<ChapterDoc>,
    onYearSelected: (Int) -> Unit,
    onOpenSubject: (String) -> Unit
) {
    val filteredSubjects = subjects.filter { it.year == selectedYear }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "اردو کتب لائبریری اور مضامین",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(10.dp))
            AcademicYearSelector(
                selectedYear = selectedYear,
                onYearSelected = onYearSelected
            )
        }

        if (filteredSubjects.isEmpty()) {
            item {
                UrduEmptyState("اس سال کے لیے ابھی کوئی مضمون دستیاب نہیں ہے۔")
            }
        } else {
            items(filteredSubjects, key = { it.id }) { subject ->
                val chapterCount = chapters.count { it.subjectId == subject.id }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenSubject(subject.id) }
                        .testTag("subject_card_${subject.code}"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(NavyDeep, RoundedCornerShape(8.dp))
                                    .border(1.dp, GoldAccent, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = subject.code,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "$chapterCount ابواب",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = subject.titleUrdu,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = subject.titleEnglish,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = subject.descriptionUrdu,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SubjectDetailScreen(
    subject: SubjectDoc,
    chapters: List<ChapterDoc>,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit
) {
    val context = LocalContext.current
    val subjectChapters = chapters.filter { it.subjectId == subject.id }.sortedBy { it.chapterNumber }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "واپس")
                }
                Spacer(Modifier.width(6.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${subject.titleUrdu} (${subject.code})",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = subject.titleEnglish,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (subject.bookSummaryUrdu.isNotBlank()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "کتاب کا تعارف اور خلاصہ",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = subject.bookSummaryUrdu,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        if (!subject.pdfUrl.isNullOrBlank()) {
                            Spacer(Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(subject.pdfUrl)))
                                    }
                                }
                            ) {
                                Icon(Icons.Default.OpenInNew, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("اردو پی ڈی ایف کتاب کھولیں")
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "ابواب کی فہرست",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (subjectChapters.isEmpty()) {
            item {
                UrduEmptyState("اس مضمون میں ابھی ابواب شامل کیے جا رہے ہیں۔")
            }
        } else {
            items(subjectChapters, key = { it.id }) { chapter ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenChapter(chapter.id) }
                        .testTag("chapter_card_${chapter.chapterNumber}"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(NavyDeep, RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${chapter.chapterNumber}",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = chapter.titleUrdu,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = chapter.titleEnglish,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "باب پڑھیں",
                            tint = GoldAccent
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChapterReaderScreen(
    chapter: ChapterDoc,
    subjectTitleUrdu: String,
    isBookmarked: Boolean,
    savedOfflineDoc: OfflineSavedDoc?,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    onSaveOffline: () -> Unit
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var showPdfPath by remember { mutableStateOf<String?>(null) }

    val tabs = listOf(
        "تشریح",
        "تعریفیں و فارمولے",
        "حسابی سوالات",
        "عملی خاکہ",
        "خلاصہ و نوٹس"
    )

    if (showPdfPath != null) {
        PdfViewerDialog(
            titleUrdu = chapter.titleUrdu,
            pdfFilePath = showPdfPath!!,
            onDismiss = { showPdfPath = null }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "واپس")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "باب ${chapter.chapterNumber}: ${chapter.titleUrdu}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$subjectTitleUrdu • ${chapter.titleEnglish}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onToggleBookmark) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = "بک مارک",
                    tint = if (isBookmarked) GoldAccent else MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onSaveOffline,
                colors = ButtonDefaults.buttonColors(containerColor = NavyDeep, contentColor = Color.White),
                modifier = Modifier.weight(1f).testTag("save_chapter_offline_button")
            ) {
                Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(if (savedOfflineDoc != null) "دوبارہ آف لائن محفوظ کریں" else "آف لائن PDF محفوظ کریں")
            }
            if (savedOfflineDoc != null && savedOfflineDoc.pdfFilePath.isNotBlank()) {
                OutlinedButton(
                    onClick = { showPdfPath = savedOfflineDoc.pdfFilePath },
                    modifier = Modifier.testTag("open_chapter_pdf_button")
                ) {
                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = GoldAccent)
                    Spacer(Modifier.width(4.dp))
                    Text("PDF دیکھیں")
                }
            }
        }

        if (!chapter.pdfUrl.isNullOrBlank()) {
            OutlinedButton(
                onClick = {
                    runCatching {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(chapter.pdfUrl)))
                    }
                },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Icon(Icons.Default.OpenInNew, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("بیرونی پی ڈی ایف لنک کھولیں")
            }
        }

        Spacer(Modifier.height(6.dp))
        ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, style = MaterialTheme.typography.labelLarge) }
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("تفصیلی اردو وضاحت", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.height(8.dp))
                            Text(chapter.explanationUrdu, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
                1 -> {
                    if (chapter.definitionsUrdu.isNotBlank()) {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("اہم تعریفیں (Definitions)", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.height(8.dp))
                                Text(chapter.definitionsUrdu, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                    if (chapter.formulasText.isNotBlank()) {
                        FormulaBox(formulasText = chapter.formulasText)
                    }
                }
                2 -> {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("حل شدہ حسابی سوالات (Solved Numericals)", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = chapter.numericalsText.ifBlank { "اس باب کے لیے حسابی سوالات جلد شامل کیے جائیں گے۔" },
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
                3 -> {
                    ElectricalDiagramCard(diagramType = chapter.practicalDiagramType)
                    if (chapter.practicalExplanationUrdu.isNotBlank()) {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("عملی طریقہ کار اور حفاظتی نکات", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.height(8.dp))
                                Text(chapter.practicalExplanationUrdu, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
                4 -> {
                    if (chapter.summaryUrdu.isNotBlank()) {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("باب کا خلاصہ", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.height(8.dp))
                                Text(chapter.summaryUrdu, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                    if (chapter.notesUrdu.isNotBlank()) {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("خصوصی امتحانی نوٹس", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                                Spacer(Modifier.height(8.dp))
                                Text(chapter.notesUrdu, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }
        }
    }
}
