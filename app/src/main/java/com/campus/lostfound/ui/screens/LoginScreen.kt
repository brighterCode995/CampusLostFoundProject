package com.campus.lostfound.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
fun LoginScreen(vm: MainViewModel, onRegister: () -> Unit, onSuccess: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF4F46E5), Color(0xFF3B82F6)))
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Search, null, Modifier.size(36.dp), tint = Color.White)
                }
                Spacer(Modifier.height(12.dp))
                Text("Campus Lost & Found", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                Text("Welcome back! Sign in to continue", fontSize = 13.sp, color = Color.White.copy(alpha = 0.85f))
            }
        }

        Card(
            Modifier
                .fillMaxWidth()
                .offset(y = (-20).dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Sign In", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextDark, modifier = Modifier.align(Alignment.Start))
                Spacer(Modifier.height(16.dp))

                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    AppTextField(
                        email, { email = it }, "Email Address",
                        leadingIcon = Icons.Outlined.Email, keyboardType = KeyboardType.Email, enabled = !loading
                    )
                    AppTextField(
                        password, { password = it }, "Password",
                        leadingIcon = Icons.Outlined.Lock, isPassword = true, enabled = !loading
                    )
                }

                error?.let {
                    Text(it, color = LostRed, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 10.dp))
                }

                Spacer(Modifier.height(20.dp))
                PrimaryButton("Log In", onClick = {
                    if (email.isBlank() || password.isBlank()) { error = "Enter your email and password"; return@PrimaryButton }
                    loading = true; error = null
                    vm.login(email, password) { err -> loading = false; if (err == null) onSuccess() else error = err }
                }, Modifier.fillMaxWidth(), enabled = !loading, loading = loading)

                var showResetDialog by remember { mutableStateOf(false) }

                TextButton(
                    onClick = { showResetDialog = true },
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text("Forgot Password?", fontSize = 13.sp, color = Primary, fontWeight = FontWeight.SemiBold)
                }

                if (showResetDialog) {
                    var resetEmail by remember { mutableStateOf(email) }
                    var resetStudentId by remember { mutableStateOf("") }
                    var newPw by remember { mutableStateOf("") }
                    var resetErr by remember { mutableStateOf<String?>(null) }
                    var resetting by remember { mutableStateOf(false) }

                    AlertDialog(
                        onDismissRequest = { if (!resetting) showResetDialog = false },
                        title = { Text("Reset Password", fontWeight = FontWeight.Bold) },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Enter your registered email, student ID, and your new password.", fontSize = 13.sp, color = TextGray)
                                AppTextField(resetEmail, { resetEmail = it }, "Registered Email", leadingIcon = Icons.Outlined.Email, keyboardType = KeyboardType.Email, enabled = !resetting)
                                AppTextField(resetStudentId, { resetStudentId = it }, "Student ID (e.g. ST10948)", leadingIcon = Icons.Outlined.Badge, enabled = !resetting)
                                AppTextField(newPw, { newPw = it }, "New Password (min 6 chars)", leadingIcon = Icons.Outlined.Lock, isPassword = true, enabled = !resetting)
                                resetErr?.let {
                                    Text(it, color = LostRed, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                }
                            }
                        },
                        confirmButton = {
                            TextButton(
                                enabled = resetEmail.isNotBlank() && resetStudentId.isNotBlank() && newPw.length >= 6 && !resetting,
                                onClick = {
                                    resetting = true; resetErr = null
                                    vm.resetPassword(resetEmail, resetStudentId, newPw) { ok ->
                                        resetting = false
                                        if (ok) {
                                            Toast.makeText(context, "Password reset successfully! Please log in.", Toast.LENGTH_LONG).show()
                                            showResetDialog = false
                                        } else {
                                            resetErr = "No matching account found with provided Email and Student ID."
                                        }
                                    }
                                }
                            ) { Text("Reset Password", fontWeight = FontWeight.Bold) }
                        },
                        dismissButton = {
                            TextButton(enabled = !resetting, onClick = { showResetDialog = false }) { Text("Cancel") }
                        }
                    )
                }
            }
        }

        Row(
            Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Don't have an account?", fontSize = 14.sp, color = TextGray)
            TextButton(onClick = onRegister) {
                Text("Register", fontSize = 14.sp, color = Primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF4F46E5), Color(0xFF3B82F6)))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Search, null, Modifier.size(36.dp), tint = Color.White)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Campus Lost & Found", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Text("Welcome back! Sign in to continue", fontSize = 13.sp, color = Color.White.copy(alpha = 0.85f))
                }
            }
            Card(
                Modifier
                    .fillMaxWidth()
                    .offset(y = (-20).dp)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Sign In", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Spacer(Modifier.height(16.dp))
                    AppTextField("", {}, "Email Address", leadingIcon = Icons.Outlined.Email)
                    Spacer(Modifier.height(12.dp))
                    AppTextField("", {}, "Password", leadingIcon = Icons.Outlined.Lock, isPassword = true)
                    Spacer(Modifier.height(20.dp))
                    PrimaryButton("Log In", onClick = {}, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}
