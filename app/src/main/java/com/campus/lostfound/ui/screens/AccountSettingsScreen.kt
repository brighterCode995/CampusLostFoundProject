package com.campus.lostfound.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*
import com.campus.lostfound.viewmodel.MainViewModel

@Composable
fun AccountSettingsScreen(vm: MainViewModel, onBack: () -> Unit) {
    val user by vm.user.collectAsState()
    val context = LocalContext.current

    var fullName by remember(user) { mutableStateOf(user?.fullName ?: "") }
    var studentId by remember(user) { mutableStateOf(user?.studentId ?: "") }
    var phone by remember(user) { mutableStateOf(user?.phone ?: "") }

    var matchNotifications by remember { mutableStateOf(true) }
    var emailAlerts by remember { mutableStateOf(true) }
    var locationSuggestions by remember { mutableStateOf(true) }

    var saving by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("Account Settings", onBack)

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Profile Summary Header Card
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, Color(0xFFF1F5F9))
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Avatar(name = fullName, size = 56.dp)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(user?.fullName ?: "Campus User", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = TextDark)
                        Text(user?.email ?: "", fontSize = 13.sp, color = TextGray)
                    }
                }
            }

            FormLabel("Personal Information")

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        placeholder = "Full Name",
                        leadingIcon = Icons.Outlined.Person,
                        enabled = !saving
                    )
                    AppTextField(
                        value = studentId,
                        onValueChange = { studentId = it },
                        placeholder = "Student ID",
                        leadingIcon = Icons.Outlined.Badge,
                        enabled = !saving
                    )
                    AppTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        placeholder = "Phone Number",
                        leadingIcon = Icons.Outlined.Phone,
                        keyboardType = KeyboardType.Phone,
                        enabled = !saving
                    )
                    AppTextField(
                        value = user?.email ?: "",
                        onValueChange = {},
                        placeholder = "Email Address",
                        leadingIcon = Icons.Outlined.Email,
                        enabled = false
                    )
                    Text("Email cannot be modified once registered.", fontSize = 11.sp, color = TextHint)
                }
            }

            FormLabel("Preferences & Alerts")

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    PreferenceSwitchRow(
                        title = "Item Match Alerts",
                        subtitle = "Notify when a matching lost/found item is posted",
                        checked = matchNotifications,
                        onCheckedChange = { matchNotifications = it }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    PreferenceSwitchRow(
                        title = "Email Notifications",
                        subtitle = "Receive updates via email for active reports",
                        checked = emailAlerts,
                        onCheckedChange = { emailAlerts = it }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    PreferenceSwitchRow(
                        title = "Campus Location Hints",
                        subtitle = "Show suggested locations when filling reports",
                        checked = locationSuggestions,
                        onCheckedChange = { locationSuggestions = it }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            PrimaryButton(
                text = "Save Changes",
                onClick = {
                    if (fullName.isBlank() || studentId.isBlank() || phone.isBlank()) {
                        Toast.makeText(context, "Please fill in all profile fields", Toast.LENGTH_SHORT).show()
                        return@PrimaryButton
                    }
                    saving = true
                    vm.updateProfile(fullName, studentId, phone) { success ->
                        saving = false
                        if (success) {
                            Toast.makeText(context, "Profile updated successfully", Toast.LENGTH_SHORT).show()
                            onBack()
                        } else {
                            Toast.makeText(context, "Failed to update profile", Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !saving,
                loading = saving
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PreferenceSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = TextDark)
            Text(subtitle, fontSize = 12.sp, color = TextGray)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Primary,
                uncheckedThumbColor = TextHint,
                uncheckedTrackColor = Color(0xFFE2E8F0)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AccountSettingsScreenPreview() {
    LostFoundTheme {
        Column(Modifier.fillMaxSize().background(ScreenBg)) {
            ScreenTopBar("Account Settings", null)
        }
    }
}
