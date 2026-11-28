package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.data.model.TestResultRecord
import com.example.ui.components.UrduEmptyState
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.SuccessGreen
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun TestResultsScreen(
    results: List<TestResultRecord>
) {
    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy • hh:mm a", Locale.getDefault()) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "ٹیسٹ نتائج اور تاریخچہ (Results History)",
                style = MaterialTheme.typography.headlineMedium
            )
            if (results.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                val avg = results.map { it.percentage }.average().toInt()
                Card(
                    colors = CardDefaults.cardColors(containerColor = NavyDeep),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("کل مکمل شدہ ٹیسٹ", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodySmall)
                            Text("${results.size}", color = GoldAccent, style = MaterialTheme.typography.headlineMedium)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("اوسط فیصد کارکردگی", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodySmall)
                            Text("$avg%", color = Color(0xFF86EFAC), style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                }
            }
        }

        if (results.isEmpty()) {
            item {
                UrduEmptyState("ابھی تک کوئی آن لائن ٹیسٹ مکمل نہیں کیا گیا۔ آن لائن ٹیسٹ سیکشن میں جا کر پہلا ٹیسٹ دیں۔")
            }
        } else {
            items(results, key = { it.id }) { item ->
                var expanded by remember(item.id) { mutableStateOf(false) }
                val dateText = item.createdAt?.toDate()?.let { dateFormat.format(it) } ?: "حالیہ"

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = !expanded },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.testTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${item.subjectName} • $dateText", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Box(
                                modifier = Modifier
                                    .background(
                                        if (item.percentage >= 50) SuccessGreen.copy(alpha = 0.15f)
                                        else MaterialTheme.colorScheme.errorContainer,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "${item.percentage}%",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (item.percentage >= 50) SuccessGreen else MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        Text(
                            text = "کل: ${item.totalQuestions} | درست: ${item.correctCount} | غلط: ${item.incorrectCount} | حاصل کردہ نمبر: ${item.obtainedMarks}",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        if (item.wrongExplanations.isNotEmpty()) {
                            Text(
                                text = if (expanded) "غلط سوالات کی وضاحت چھپائیں" else "غلط سوالات کی وضاحت دیکھیں (${item.wrongExplanations.size})",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                            AnimatedVisibility(visible = expanded) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    item.wrongExplanations.forEach { exp ->
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f), RoundedCornerShape(10.dp))
                                                .padding(10.dp)
                                        ) {
                                            Text(exp, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
