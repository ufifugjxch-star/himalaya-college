package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.OfflineSavedDoc
import com.example.ui.components.PdfViewerDialog
import com.example.ui.components.UrduEmptyState
import com.example.ui.theme.GoldAccent

@Composable
fun OfflineLibraryScreen(
    offlineItems: List<OfflineSavedDoc>,
    onDeleteItem: (String) -> Unit
) {
    var activePdf by remember { mutableStateOf<Pair<String, String>?>(null) }

    if (activePdf != null) {
        PdfViewerDialog(
            titleUrdu = activePdf!!.first,
            pdfFilePath = activePdf!!.second,
            onDismiss = { activePdf = null }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "آف لائن محفوظ شدہ کتب، نوٹس اور پرچہ جات",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "یہ مواد انٹرنیٹ کے بغیر بھی پڑھا جا سکتا ہے۔",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (offlineItems.isEmpty()) {
            item {
                UrduEmptyState("ابھی تک کوئی باب یا پرچہ آف لائن محفوظ نہیں کیا گیا۔ کسی بھی کتاب کے باب یا سابقہ پرچے پر 'PDF محفوظ کریں' دبائیں۔")
            }
        } else {
            items(offlineItems, key = { it.id }) { doc ->
                var expanded by remember(doc.id) { mutableStateOf(false) }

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
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(doc.titleUrdu, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(doc.subtitleUrdu, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onDeleteItem(doc.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "حذف کریں", tint = MaterialTheme.colorScheme.error)
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (doc.pdfFilePath.isNotBlank()) {
                                OutlinedButton(onClick = { activePdf = doc.titleUrdu to doc.pdfFilePath }) {
                                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = GoldAccent)
                                    Spacer(Modifier.width(6.dp))
                                    Text("PDF کھولیں")
                                }
                            }
                            OutlinedButton(onClick = { expanded = !expanded }) {
                                Text(if (expanded) "متن چھپائیں" else "آف لائن پڑھیں")
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Text(
                                text = doc.bodyText,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
