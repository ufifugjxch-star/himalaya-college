package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BookmarkItem
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc
import com.example.ui.components.AcademicYearSelector
import com.example.ui.components.UrduEmptyState
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.RoyalBlue

@Composable
fun ImportantQuestionsScreen(
    selectedYear: Int,
    subjects: List<SubjectDoc>,
    questions: List<QuestionDoc>,
    bookmarks: List<BookmarkItem>,
    onYearSelected: (Int) -> Unit,
    onToggleBookmark: (QuestionDoc, String, Boolean) -> Unit
) {
    var selectedSubjectId by remember(selectedYear) { mutableStateOf<String?>(null) }
    var selectedType by remember { mutableStateOf("ALL") } // ALL, SHORT, LONG, NUMERICAL

    val yearSubjects = subjects.filter { it.year == selectedYear }
    val filtered = questions.filter { q ->
        q.year == selectedYear &&
            (selectedSubjectId == null || q.subjectId == selectedSubjectId) &&
            (selectedType == "ALL" || q.questionType == selectedType)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "اہم امتحانی سوالات اور جوابات",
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
                    "ALL" to "تمام اقسام",
                    "SHORT" to "مختصر سوالات",
                    "LONG" to "تفصیلی سوالات",
                    "NUMERICAL" to "حسابی سوالات"
                ).forEach { (key, label) ->
                    FilterChip(
                        selected = selectedType == key,
                        onClick = { selectedType = key },
                        label = { Text(label) }
                    )
                }
            }

            if (yearSubjects.isNotEmpty()) {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedSubjectId == null,
                        onClick = { selectedSubjectId = null },
                        label = { Text("تمام مضامین") }
                    )
                    yearSubjects.forEach { subj ->
                        FilterChip(
                            selected = selectedSubjectId == subj.id,
                            onClick = { selectedSubjectId = subj.id },
                            label = { Text(subj.titleUrdu) }
                        )
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                UrduEmptyState("منتخب فلٹر کے لیے کوئی سوال نہیں ملا۔")
            }
        } else {
            items(filtered, key = { it.id }) { question ->
                val subjectName = subjects.firstOrNull { it.id == question.subjectId }?.titleUrdu ?: "الیکٹریکل"
                val isBookmarked = bookmarks.any { it.itemType == "QUESTION" && it.itemId == question.id }
                var expanded by remember(question.id) { mutableStateOf(false) }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = !expanded },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                val typeLabel = when (question.questionType) {
                                    "LONG" -> "تفصیلی (${question.marks} نمبر)"
                                    "NUMERICAL" -> "حسابی (${question.marks} نمبر)"
                                    else -> "مختصر (${question.marks} نمبر)"
                                }
                                Box(
                                    modifier = Modifier
                                        .background(RoyalBlue.copy(alpha = 0.14f), RoundedCornerShape(8.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(typeLabel, style = MaterialTheme.typography.labelMedium, color = RoyalBlue)
                                }
                                if (question.frequentInPastPapers) {
                                    Box(
                                        modifier = Modifier
                                            .background(GoldAccent.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text("بار بار آنے والا", style = MaterialTheme.typography.labelMedium, color = NavyDeep)
                                    }
                                }
                            }
                            IconButton(onClick = { onToggleBookmark(question, subjectName, isBookmarked) }) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = "بک مارک",
                                    tint = if (isBookmarked) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = question.questionUrdu,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = subjectName,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (expanded) "جواب چھپائیں" else "جواب دیکھیں",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                                Spacer(Modifier.width(4.dp))
                                Icon(
                                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp)
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = "مکمل اردو جواب:",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = question.answerUrdu,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
