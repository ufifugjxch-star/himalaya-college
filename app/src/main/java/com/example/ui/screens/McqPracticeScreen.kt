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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.data.model.BookmarkItem
import com.example.data.model.ChapterDoc
import com.example.data.model.McqDoc
import com.example.data.model.SubjectDoc
import com.example.ui.components.AcademicYearSelector
import com.example.ui.components.UrduEmptyState
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ErrorRedContainer
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

@Composable
fun McqPracticeScreen(
    selectedYear: Int,
    subjects: List<SubjectDoc>,
    chapters: List<ChapterDoc>,
    mcqs: List<McqDoc>,
    bookmarks: List<BookmarkItem>,
    onYearSelected: (Int) -> Unit,
    onToggleBookmark: (McqDoc, String, Boolean) -> Unit
) {
    var practiceMode by remember { mutableStateOf("SUBJECT") } // SUBJECT, CHAPTER, RANDOM, BOOKMARKED
    var selectedSubjectId by remember(selectedYear) { mutableStateOf<String?>(null) }
    var selectedChapterId by remember(selectedYear, selectedSubjectId) { mutableStateOf<String?>(null) }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    val pickedOptions = remember { mutableStateMapOf<String, Int>() }

    val yearSubjects = subjects.filter { it.year == selectedYear }
    val subjectChapters = chapters.filter { it.year == selectedYear && (selectedSubjectId == null || it.subjectId == selectedSubjectId) }
    val bookmarkedMcqIds = remember(bookmarks) {
        bookmarks.filter { it.itemType == "MCQ" }.map { it.itemId }.toSet()
    }

    val displayedMcqs = remember(selectedYear, practiceMode, selectedSubjectId, selectedChapterId, shuffleSeed, mcqs, bookmarkedMcqIds) {
        when (practiceMode) {
            "BOOKMARKED" -> mcqs.filter { it.id in bookmarkedMcqIds }
            "RANDOM" -> mcqs.filter { it.year == selectedYear }.shuffled(java.util.Random(shuffleSeed.toLong() + 7))
            "CHAPTER" -> mcqs.filter {
                it.year == selectedYear &&
                    (selectedSubjectId == null || it.subjectId == selectedSubjectId) &&
                    (selectedChapterId == null || it.chapterId == selectedChapterId)
            }
            else -> mcqs.filter {
                it.year == selectedYear && (selectedSubjectId == null || it.subjectId == selectedSubjectId)
            }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "کثیر الانتخابی سوالات (MCQs) کی مشق",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(Modifier.height(10.dp))
            AcademicYearSelector(selectedYear = selectedYear, onYearSelected = onYearSelected)
            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "SUBJECT" to "مضمون وار",
                    "CHAPTER" to "باب وار",
                    "RANDOM" to "بے ترتیب مشق",
                    "BOOKMARKED" to "بک مارک شدہ (${bookmarkedMcqIds.size})"
                ).forEach { (mode, label) ->
                    FilterChip(
                        selected = practiceMode == mode,
                        onClick = { practiceMode = mode },
                        label = { Text(label) }
                    )
                }
            }

            if (practiceMode == "RANDOM") {
                OutlinedButton(
                    onClick = {
                        pickedOptions.clear()
                        shuffleSeed++
                    },
                    modifier = Modifier.testTag("shuffle_mcqs_button")
                ) {
                    Icon(Icons.Default.Shuffle, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("سوالات کی ترتیب بدلیں")
                }
            }

            if (practiceMode == "SUBJECT" || practiceMode == "CHAPTER") {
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
            }

            if (practiceMode == "CHAPTER" && subjectChapters.isNotEmpty()) {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedChapterId == null,
                        onClick = { selectedChapterId = null },
                        label = { Text("تمام ابواب") }
                    )
                    subjectChapters.forEach { ch ->
                        FilterChip(
                            selected = selectedChapterId == ch.id,
                            onClick = { selectedChapterId = ch.id },
                            label = { Text("باب ${ch.chapterNumber}: ${ch.titleUrdu}") }
                        )
                    }
                }
            }
        }

        if (displayedMcqs.isEmpty()) {
            item {
                UrduEmptyState(
                    if (practiceMode == "BOOKMARKED") "ابھی تک کوئی ایم سی کیو بک مارک نہیں کیا گیا۔"
                    else "اس انتخاب کے لیے کوئی سوال دستیاب نہیں ہے۔"
                )
            }
        } else {
            itemsIndexed(displayedMcqs, key = { _, item -> item.id }) { idx, mcq ->
                val selectedOption = pickedOptions[mcq.id]
                val subjectName = subjects.firstOrNull { it.id == mcq.subjectId }?.titleUrdu ?: "الیکٹریکل"
                val isBookmarked = mcq.id in bookmarkedMcqIds

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "سوال ${idx + 1} • $subjectName",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                            IconButton(onClick = { onToggleBookmark(mcq, subjectName, isBookmarked) }) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = "بک مارک",
                                    tint = if (isBookmarked) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Text(
                            text = mcq.questionUrdu,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(10.dp))

                        mcq.options.forEachIndexed { optIndex, optionText ->
                            val isSelected = selectedOption == optIndex
                            val isCorrect = optIndex == mcq.correctIndex
                            val revealed = selectedOption != null

                            val bgColor = when {
                                !revealed -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                isCorrect -> SuccessGreenContainer
                                isSelected && !isCorrect -> ErrorRedContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                            }
                            val borderColor = when {
                                !revealed -> Color.Transparent
                                isCorrect -> SuccessGreen
                                isSelected && !isCorrect -> ErrorRed
                                else -> Color.Transparent
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(bgColor)
                                    .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                                    .clickable(enabled = !revealed) {
                                        pickedOptions[mcq.id] = optIndex
                                    }
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (revealed && (isCorrect || isSelected)) Color.Black else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                if (revealed && isCorrect) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = "درست", tint = SuccessGreen)
                                } else if (revealed && isSelected && !isCorrect) {
                                    Icon(Icons.Default.Cancel, contentDescription = "غلط", tint = ErrorRed)
                                }
                            }
                        }

                        if (selectedOption != null) {
                            Spacer(Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Column {
                                    Text(
                                        text = if (selectedOption == mcq.correctIndex) "شاباش! درست جواب" else "وضاحت (Explanation):",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = mcq.explanationUrdu,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
