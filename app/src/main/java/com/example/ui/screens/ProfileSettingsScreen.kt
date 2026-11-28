package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import coil.compose.AsyncImage
import com.example.data.firebase.GoogleAuthHelper
import com.example.data.model.UserProfile
import com.example.ui.components.AcademicYearSelector
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldBright
import com.example.ui.theme.NavyDeep
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun ProfileSettingsScreen(
    profile: UserProfile?,
    isAdmin: Boolean,
    bookmarkCount: Int,
    testCount: Int,
    onSaveProfile: (String, String, Int, Boolean, Boolean) -> Unit,
    onOpenAdminPanel: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val firebaseUser = Firebase.auth.currentUser

    var fullName by remember(profile?.fullName) {
        mutableStateOf(profile?.fullName?.ifBlank { firebaseUser?.displayName ?: "طالب علم" } ?: (firebaseUser?.displayName ?: "طالب علم"))
    }
    var rollNumber by remember(profile?.rollNumber) { mutableStateOf(profile?.rollNumber ?: "") }
    var academicYear by remember(profile?.academicYear) { mutableIntStateOf(profile?.academicYear ?: 1) }
    var darkTheme by remember(profile?.darkTheme) { mutableStateOf(profile?.darkTheme ?: false) }
    var nastaliqFont by remember(profile?.nastaliqFont) { mutableStateOf(profile?.nastaliqFont ?: true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("میری پروفائل اور ترتیبات", style = MaterialTheme.typography.headlineMedium)

        Card(
            colors = CardDefaults.cardColors(containerColor = NavyDeep),
            shape = RoundedCornerShape(20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val photoUrl = profile?.photoUrl ?: firebaseUser?.photoUrl?.toString()
                if (!photoUrl.isNullOrBlank()) {
                    AsyncImage(
                        model = photoUrl,
                        contentDescription = "پروفائل تصویر",
                        modifier = Modifier.size(62.dp).clip(CircleShape)
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(62.dp)
                            .background(GoldAccent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = NavyDeep, modifier = Modifier.size(34.dp))
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(fullName, style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                    Text(
                        text = firebaseUser?.email ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = GoldBright
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "بک مارکس: $bookmarkCount  •  ٹیسٹ ریکارڈ: $testCount",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }

        if (isAdmin) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("مجاز ایڈمنسٹریٹر رسائی", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("آپ نصاب، کتب، ایم سی کیوز اور اعلانات شامل کر سکتے ہیں۔", style = MaterialTheme.typography.bodySmall)
                    }
                    Button(
                        onClick = onOpenAdminPanel,
                        colors = ButtonDefaults.buttonColors(containerColor = NavyDeep, contentColor = Color.White)
                    ) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("ایڈمن پینل")
                    }
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("طالب علم کی معلومات", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text("مکمل نام") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = rollNumber,
                    onValueChange = { rollNumber = it },
                    label = { Text("رول نمبر (مثال: DAE-EL-104)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("موجودہ تعلیمی سال:", style = MaterialTheme.typography.labelLarge)
                AcademicYearSelector(
                    selectedYear = academicYear,
                    onYearSelected = { academicYear = it }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("تاریک تھیم (Dark Mode)", style = MaterialTheme.typography.titleSmall)
                        Text("رات کے وقت مطالعہ کے لیے گہرا نیلا تھیم", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = darkTheme, onCheckedChange = { darkTheme = it })
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("نستعلیق اردو فونٹ", style = MaterialTheme.typography.titleSmall)
                        Text("سرخیوں کے لیے خوبصورت اردو نستعلیق طرزِ تحریر", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = nastaliqFont, onCheckedChange = { nastaliqFont = it })
                }

                Button(
                    onClick = { onSaveProfile(fullName, rollNumber, academicYear, darkTheme, nastaliqFont) },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyDeep, contentColor = Color.White),
                    modifier = Modifier.fillMaxWidth().height(50.dp).testTag("save_profile_button")
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("پروفائل اور ترتیبات محفوظ کریں")
                }
            }
        }

        OutlinedButton(
            onClick = {
                GoogleAuthHelper.signOut(credentialManager = credentialManager, scope = scope)
            },
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("sign_out_button")
        ) {
            Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = MaterialTheme.colorScheme.error)
            Spacer(Modifier.width(8.dp))
            Text("لاگ آؤٹ کریں", color = MaterialTheme.colorScheme.error)
        }
    }
}
