package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.OfflineSavedDoc
import com.example.data.model.PastPaperDoc
import com.example.ui.components.AcademicYearSelector
import com.example.ui.components.PdfViewerDialog
import com.example.ui.components.UrduEmptyState
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep

@Composable
fun PastPapersScreen(
    selectedYear: Int,
    pastPapers: List<PastPaperDoc>,
    offlineItems: List<OfflineSavedDoc>,
    onYearSelected: (Int) -> Unit,
    onSavePaperOffline: (PastPaperDoc) -> Unit
) {
    val context = LocalContext.current
    val filtered = pastPapers.filter { it.year == selectedYear }
    var activePdfPair by remember { mutableStateOf<Pair<String, String>?>(null) }

    if (activePdfPair != null) {
        PdfViewerDialog(
            titleUrdu = activePdfPair!!.first,
            pdfFilePath = activePdfPair!!.second,
            onDismiss = { activePdfPair = null }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "سابقہ امتحانی پرچہ جات مع اردو حل",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(Modifier.height(10.dp))
            AcademicYearSelector(selectedYear = selectedYear, onYearSelected = onYearSelected)
        }

        if (filtered.isEmpty()) {
            item {
                UrduEmptyState("اس سال کے لیے ابھی کوئی سابقہ پرچہ دستیاب نہیں ہے۔")
            }
        } else {
            items(filtered, key = { it.id }) { paper ->
                var showSolution by remember(paper.id) { mutableStateOf(false) }
                val offlineId = "paper_${paper.id}".replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
                val saved = offlineItems.firstOrNull { it.id == offlineId }

                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(NavyDeep, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${paper.sessionUrdu} ${paper.examYear}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = GoldAccent
                                )
                            }
                            Text(paper.subjectNameUrdu, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.tertiary)
                        }

                        Text(paper.titleUrdu, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(paper.questionsUrdu, style = MaterialTheme.typography.bodyMedium)

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            if (paper.solutionsUrdu.isNotBlank()) {
                                OutlinedButton(
                                    onClick = { showSolution = !showSolution },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(if (showSolution) "حل چھپائیں" else "اردو حل دیکھیں")
                                }
                            }
                            Button(
                                onClick = { onSavePaperOffline(paper) },
                                colors = ButtonDefaults.buttonColors(containerColor = NavyDeep, contentColor = Color.White),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Download, contentDescription = null)
                                Spacer(Modifier.width(4.dp))
                                Text(if (saved != null) "محفوظ شدہ" else "PDF محفوظ کریں")
                            }
                        }

                        if (saved != null && saved.pdfFilePath.isNotBlank()) {
                            OutlinedButton(
                                onClick = { activePdfPair = paper.titleUrdu to saved.pdfFilePath },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = GoldAccent)
                                Spacer(Modifier.width(6.dp))
                                Text("محفوظ پی ڈی ایف پرچہ دیکھیں")
                            }
                        }

                        if (!paper.pdfUrl.isNullOrBlank()) {
                            OutlinedButton(
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(paper.pdfUrl)))
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.OpenInNew, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("اصل بورڈ پی ڈی ایف لنک کھولیں")
                            }
                        }

                        AnimatedVisibility(visible = showSolution) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Column {
                                    Text("مکمل اردو حل:", style = MaterialTheme.typography.labelLarge)
                                    Spacer(Modifier.height(4.dp))
                                    Text(paper.solutionsUrdu, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
