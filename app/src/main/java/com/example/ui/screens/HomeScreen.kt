package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AnnouncementDoc
import com.example.data.model.SubjectDoc
import com.example.data.model.TestResultRecord
import com.example.ui.components.AcademicYearSelector
import com.example.ui.components.CollegeHeroBanner
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.RoyalBlue

data class PortalRouteAction(
    val route: String,
    val titleUrdu: String,
    val subtitleUrdu: String,
    val icon: ImageVector,
    val accentColor: Color,
    val testTag: String
)

@Composable
fun HomeScreen(
    studentName: String,
    selectedYear: Int,
    isAdmin: Boolean,
    announcements: List<AnnouncementDoc>,
    subjects: List<SubjectDoc>,
    recentResults: List<TestResultRecord>,
    offlineCount: Int,
    onYearSelected: (Int) -> Unit,
    onNavigate: (String) -> Unit,
    onOpenSubject: (String) -> Unit
) {
    val yearAnnouncements = announcements.filter { it.yearFilter == 0 || it.yearFilter == selectedYear }
    val yearSubjects = subjects.filter { it.year == selectedYear }

    val quickActions = buildList {
        add(PortalRouteAction("books", "کتابیں و مضامین", "مکمل اردو نصاب", Icons.AutoMirrored.Filled.MenuBook, RoyalBlue, "action_books"))
        add(PortalRouteAction("questions", "اہم سوالات", "مختصر، تفصیلی، حسابی", Icons.Default.HelpOutline, NavyDeep, "action_questions"))
        add(PortalRouteAction("mcqs", "کثیر الانتخابی سوالات", "مشق مع وضاحت", Icons.Default.Quiz, GoldAccent, "action_mcqs"))
        add(PortalRouteAction("test", "آن لائن ٹیسٹ", "خود ٹیسٹ بنائیں", Icons.Default.Assignment, Color(0xFF0F766E), "action_test"))
        add(PortalRouteAction("papers", "سابقہ پرچہ جات", "سالانہ پرچے مع حل", Icons.Default.Description, Color(0xFF6D28D9), "action_papers"))
        add(PortalRouteAction("results", "نتائج اور ریکارڈ", "کارکردگی کا جائزہ", Icons.Default.BarChart, Color(0xFFB45309), "action_results"))
        add(PortalRouteAction("offline", "آف لائن مواد", "$offlineCount محفوظ فائلیں", Icons.Default.CloudDone, Color(0xFF1D4ED8), "action_offline"))
        add(PortalRouteAction("profile", "میری پروفائل", "ترتیبات و تھیم", Icons.Default.Person, Color(0xFF334155), "action_profile"))
        if (isAdmin) {
            add(PortalRouteAction("admin", "ایڈمن پینل", "مواد شامل کریں", Icons.Default.AdminPanelSettings, Color(0xFF991B1B), "action_admin"))
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            CollegeHeroBanner(
                studentName = studentName,
                selectedYear = selectedYear
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "اپنا تعلیمی سال منتخب کریں",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                AcademicYearSelector(
                    selectedYear = selectedYear,
                    onYearSelected = onYearSelected
                )
            }
        }

        if (yearAnnouncements.isNotEmpty()) {
            item {
                Text(
                    text = "کالج اعلانات",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            items(yearAnnouncements.take(3), key = { it.id }) { notice ->
                val isImportant = notice.priority == "IMPORTANT"
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isImportant)
                            MaterialTheme.colorScheme.secondaryContainer
                        else MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.Campaign,
                            contentDescription = "اعلان",
                            tint = if (isImportant) GoldAccent else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = notice.titleUrdu,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = notice.bodyUrdu,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "تعلیمی سیکشنز",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                quickActions.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { action ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable { onNavigate(action.route) }
                                    .testTag(action.testTag),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(action.accentColor.copy(alpha = 0.14f), RoundedCornerShape(12.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = action.icon,
                                            contentDescription = action.titleUrdu,
                                            tint = action.accentColor
                                        )
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = action.titleUrdu,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = action.subtitleUrdu,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                        if (rowItems.size == 1) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "منتخب سال کے مضامین",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "سب دیکھیں",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier
                        .clickable { onNavigate("books") }
                        .padding(6.dp)
                )
            }
        }

        items(yearSubjects, key = { it.id }) { subject ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenSubject(subject.id) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(NavyDeep, RoundedCornerShape(10.dp))
                            .border(1.dp, GoldAccent, RoundedCornerShape(10.dp))
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = subject.code,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = subject.titleUrdu,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = subject.titleEnglish,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        if (recentResults.isNotEmpty()) {
            val latest = recentResults.first()
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigate("results") },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "آخری آن لائن ٹیسٹ نتیجہ",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = latest.testTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "نمبر: ${latest.obtainedMarks}/${latest.totalQuestions} (${latest.percentage}%)",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = "نتائج",
                            tint = GoldAccent,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
            }
        }
    }
}
