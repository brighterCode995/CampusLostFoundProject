package com.campus.lostfound.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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
fun ProfileScreen(
    vm: MainViewModel,
    onMyReports: () -> Unit,
    onSettings: () -> Unit,
    onAccountSettings: () -> Unit,
    onHelpSupport: () -> Unit,
    onAbout: () -> Unit,
    onLogout: () -> Unit
) {
    val user by vm.user.collectAsState()
    val context = LocalContext.current
    var showPassword by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("Profile", null) {
            IconButton(
                onClick = onSettings,
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9))
            ) {
                Icon(Icons.Outlined.Settings, "Settings", tint = TextDark, modifier = Modifier.size(20.dp))
            }
        }

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Profile Info Card
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, Color(0xFFF1F5F9))
            ) {
                Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Avatar(name = user?.fullName ?: "", size = 64.dp)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(user?.fullName ?: "Campus User", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Primary.copy(alpha = 0.1f)
                        ) {
                            Text(
                                "ID: ${user?.studentId ?: "N/A"}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Text(user?.email ?: "", fontSize = 13.sp, color = TextGray)
                        Text(user?.phone ?: "", fontSize = 12.sp, color = TextHint)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("Account", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextHint, modifier = Modifier.padding(horizontal = 4.dp))
            Spacer(Modifier.height(8.dp))

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    MenuRow(Icons.Outlined.Description, "My Reports", onClick = onMyReports)
                    MenuRow(Icons.Outlined.Settings, "Account Settings", onClick = onAccountSettings)
                    MenuRow(Icons.Outlined.Lock, "Change Password", onClick = { showPassword = true })
                    MenuRow(Icons.Outlined.HelpOutline, "Help & Support", onClick = onHelpSupport)
                    MenuRow(Icons.Outlined.Info, "About Campus Lost & Found", onClick = onAbout, showDivider = false)
                }
            }

            Spacer(Modifier.height(24.dp))
            OutlinedButton(
                onClick = onLogout,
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

    if (showPassword) {
        var pw by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showPassword = false },
            title = { Text("Change Password", fontWeight = FontWeight.Bold) },
            text = { AppTextField(pw, { pw = it }, "New password (min 6 characters)", isPassword = true) },
            confirmButton = {
                TextButton(
                    enabled = pw.length >= 6,
                    onClick = {
                        vm.changePassword(pw) {
                            Toast.makeText(context, "Password updated successfully", Toast.LENGTH_SHORT).show()
                            showPassword = false
                        }
                    }
                ) { Text("Save", fontWeight = FontWeight.Bold) }
            },
            dismissButton = { TextButton(onClick = { showPassword = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun MenuRow(icon: ImageVector, label: String, onClick: () -> Unit, showDivider: Boolean = true) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Primary, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(14.dp))
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TextDark, modifier = Modifier.weight(1f))
        Icon(Icons.Outlined.ChevronRight, null, tint = TextHint, modifier = Modifier.size(20.dp))
    }
    if (showDivider) {
        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = Color(0xFFF1F5F9))
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
        ) {
            ScreenTopBar("Profile", null)
            Card(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Avatar(name = "Sarah Miller", size = 56.dp)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text("Sarah Miller", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("ID: ST10948", fontSize = 12.sp, color = Primary)
                    }
                }
            }
        }
    }
}
