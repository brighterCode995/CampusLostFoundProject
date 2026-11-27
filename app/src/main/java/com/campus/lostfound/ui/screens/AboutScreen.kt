package com.campus.lostfound.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campus.lostfound.ui.components.ScreenTopBar
import com.campus.lostfound.ui.theme.*

@Composable
fun AboutScreen(onBack: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("About App", onBack)

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Hero App Card
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, Color(0xFFF1F5F9))
            ) {
                Column(
                    Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(Color(0xFF4F46E5), Color(0xFF3B82F6)))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Search, null, Modifier.size(40.dp), tint = Color.White)
                    }

                    Spacer(Modifier.height(14.dp))
                    Text("Campus Lost & Found", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Primary.copy(alpha = 0.1f),
                        modifier = Modifier.padding(top = 6.dp)
                    ) {
                        Text(
                            "Version 1.0.0",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }

                    Spacer(Modifier.height(14.dp))
                    Text(
                        "Connecting the campus community to quickly report, locate, and recover lost belongings safely and efficiently.",
                        fontSize = 13.sp,
                        color = TextGray,
                        textAlign = TextAlign.Center,
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("Key Features", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextHint, modifier = Modifier.align(Alignment.Start))
            Spacer(Modifier.height(8.dp))

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    FeatureRow(
                        icon = Icons.Outlined.AddCircleOutline,
                        title = "Instant Item Reporting",
                        description = "Quickly log lost or found items with photos, categories, and campus locations."
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    FeatureRow(
                        icon = Icons.Outlined.Search,
                        title = "Campus-wide Smart Search",
                        description = "Filter items by name, category, or location to instantly find matching reports."
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    FeatureRow(
                        icon = Icons.Outlined.Call,
                        title = "Verified Direct Contact",
                        description = "Reach reporters directly via phone or campus contact for swift item return."
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    FeatureRow(
                        icon = Icons.Outlined.CheckCircle,
                        title = "Real-Time Status Tracking",
                        description = "Track your reports and mark items as recovered when successfully handed back."
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("Campus Privacy & Safety", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextHint, modifier = Modifier.align(Alignment.Start))
            Spacer(Modifier.height(8.dp))

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.Shield, null, tint = Primary, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(10.dp))
                        Text("Student Data Protection", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
                    }
                    Text(
                        "All personal data is stored securely and used exclusively for facilitating lost & found item recovery within the official campus community.",
                        fontSize = 12.sp,
                        color = TextGray,
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
            Text(
                "© 2025 Campus Lost & Found System.\nAll Rights Reserved.",
                fontSize = 12.sp,
                color = TextHint,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun FeatureRow(icon: ImageVector, title: String, description: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFEEF2FF)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Primary, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
            Text(description, fontSize = 12.sp, color = TextGray, lineHeight = 17.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    LostFoundTheme {
        Column(Modifier.fillMaxSize().background(ScreenBg)) {
            ScreenTopBar("About App", null)
        }
    }
}
