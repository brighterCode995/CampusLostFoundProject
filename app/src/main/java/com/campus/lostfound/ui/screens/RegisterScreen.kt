package com.campus.lostfound.ui.screens

import android.util.Patterns
import android.widget.Toast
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
fun RegisterScreen(vm: MainViewModel, onBack: () -> Unit, onLogin: () -> Unit, onSuccess: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var sid by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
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
        ScreenTopBar("", onBack)

        Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
            Text("Create Account", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text("Join the campus community to track and report items", fontSize = 14.sp, color = TextGray, modifier = Modifier.padding(top = 4.dp, bottom = 20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    AppTextField(name, { name = it }, "Full Name", leadingIcon = Icons.Outlined.Person, enabled = !loading)
                    AppTextField(sid, { sid = it }, "Student/Staff ID", leadingIcon = Icons.Outlined.Badge, enabled = !loading)
                    AppTextField(email, { email = it }, "Email Address", leadingIcon = Icons.Outlined.Email, keyboardType = KeyboardType.Email, enabled = !loading)
                    AppTextField(phone, { phone = it }, "Phone Number", leadingIcon = Icons.Outlined.Phone, keyboardType = KeyboardType.Phone, enabled = !loading)
                    AppTextField(password, { password = it }, "Password (min 6 chars)", leadingIcon = Icons.Outlined.Lock, isPassword = true, enabled = !loading)

                    error?.let { Text(it, color = LostRed, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 4.dp)) }

                    Spacer(Modifier.height(8.dp))
                    PrimaryButton("Create Account", onClick = {
                        error = when {
                            listOf(name, sid, email, phone, password).any { it.isBlank() } -> "Please fill in all fields"
                            !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Enter a valid email address"
                            password.length < 6 -> "Password must be at least 6 characters"
                            else -> null
                        }
                        if (error == null) {
                            loading = true
                            vm.register(name, sid, email, phone, password) { err ->
                                loading = false
                                if (err == null) { Toast.makeText(context, "Account created successfully!", Toast.LENGTH_SHORT).show(); onSuccess() }
                                else error = err
                            }
                        }
                    }, Modifier.fillMaxWidth(), enabled = !loading, loading = loading)
                }
            }

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Already have an account?", fontSize = 14.sp, color = TextGray)
                TextButton(onClick = onLogin) { Text("Log In", fontSize = 14.sp, color = Primary, fontWeight = FontWeight.Bold) }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
                .padding(20.dp)
        ) {
            Text("Create Account", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text("Join the campus community", fontSize = 14.sp, color = TextGray)
            Spacer(Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppTextField("", {}, "Full Name", leadingIcon = Icons.Outlined.Person)
                    AppTextField("", {}, "Email Address", leadingIcon = Icons.Outlined.Email)
                    AppTextField("", {}, "Password", leadingIcon = Icons.Outlined.Lock, isPassword = true)
                    PrimaryButton("Create Account", onClick = {}, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}
