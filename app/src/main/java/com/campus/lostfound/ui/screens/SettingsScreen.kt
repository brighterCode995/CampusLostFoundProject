package com.campus.lostfound.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Help
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*
import com.campus.lostfound.viewmodel.MainViewModel

@Composable
fun SettingsScreen(
    vm: MainViewModel,
    onBack: () -> Unit,
    onAccountSettings: () -> Unit,
    onHelpSupport: () -> Unit,
    onAbout: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    var showPasswordDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("Settings", onBack)

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text("General Settings", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextHint, modifier = Modifier.padding(horizontal = 4.dp))
            Spacer(Modifier.height(8.dp))

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    SettingsRow(Icons.Outlined.Person, "Account Settings", "Manage profile, student ID & phone", onClick = onAccountSettings)
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    SettingsRow(Icons.Outlined.Lock, "Change Password", "Update account security password", onClick = { showPasswordDialog = true })
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    SettingsRow(Icons.AutoMirrored.Outlined.Help, "Help & Support", "FAQs, contact support & feedback", onClick = onHelpSupport)
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    SettingsRow(Icons.Outlined.Info, "About Campus Lost & Found", "Version, mission & features", onClick = onAbout)
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    SettingsRow(Icons.Outlined.Shield, "Privacy Policy & Terms", "Data usage & safety guidelines", onClick = { showPrivacyDialog = true })
                }
            }

            Spacer(Modifier.height(28.dp))

            OutlinedButton(
                onClick = { showLogoutDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.5.dp, LostRed),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = LostRed)
            ) {
                Icon(Icons.AutoMirrored.Outlined.Logout, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Log Out", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(24.dp))
        }
    }

    if (showPasswordDialog) {
        var pw by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showPasswordDialog = false },
            title = { Text("Change Password", fontWeight = FontWeight.Bold) },
            text = { AppTextField(pw, { pw = it }, "New password (min 6 characters)", isPassword = true) },
            confirmButton = {
                TextButton(
                    enabled = pw.length >= 6,
                    onClick = {
                        vm.changePassword(pw) {
                            Toast.makeText(context, "Password updated successfully", Toast.LENGTH_SHORT).show()
                            showPasswordDialog = false
                        }
                    }
                ) { Text("Save", fontWeight = FontWeight.Bold) }
            },
            dismissButton = { TextButton(onClick = { showPasswordDialog = false }) { Text("Cancel") } }
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text("Privacy Policy & Terms", fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "Campus Lost & Found respects student privacy. Data collected (name, student ID, email, phone) is exclusively utilized to connect item reporters with owners within the campus network. We do not share data with third parties.",
                    fontSize = 13.sp,
                    color = TextGray,
                    lineHeight = 19.sp
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text("Close", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Log Out", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to log out of your account?", fontSize = 14.sp, color = TextGray) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text("Log Out", color = LostRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun SettingsRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Primary, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text(subtitle, fontSize = 11.sp, color = TextGray)
        }
        Icon(Icons.Outlined.ChevronRight, null, tint = TextHint, modifier = Modifier.size(20.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    LostFoundTheme {
        Column(Modifier.fillMaxSize().background(ScreenBg)) {
            ScreenTopBar("Settings", null)
        }
    }
}
