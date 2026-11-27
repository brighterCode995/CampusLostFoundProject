package com.campus.lostfound.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.campus.lostfound.ui.components.PrimaryButton
import com.campus.lostfound.ui.theme.*

private data class Page(val icon: ImageVector, val title: String, val body: String, val badgeColor: Color)

private val pages = listOf(
    Page(
        Icons.Outlined.Work,
        "Lost Something?\nFound Something?",
        "Quickly report, search and recover lost items within your university campus community.",
        Color(0xFFEEF2FF)
    ),
    Page(
        Icons.Outlined.Search,
        "Search Campus-Wide",
        "Browse items reported by fellow students and staff by category, date, or exact campus location.",
        Color(0xFFECFDF5)
    ),
    Page(
        Icons.Outlined.Handshake,
        "Reconnect Safely",
        "Directly contact reporters and mark items as recovered once they are back in the right hands.",
        Color(0xFFFEF2F2)
    )
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WelcomeScreen(onGetStarted: () -> Unit, onLogin: () -> Unit) {
    val pager = rememberPagerState { pages.size }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(20.dp))
        HorizontalPager(pager, Modifier.weight(1f)) { i ->
            val p = pages[i]
            Column(
                Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Box(
                            Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                                .background(p.badgeColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                Modifier
                                    .size(96.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(listOf(Primary, Color(0xFF6366F1)))
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(p.icon, null, Modifier.size(48.dp), tint = Color.White)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(36.dp))
                Text(
                    p.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = TextDark,
                    lineHeight = 30.sp
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    p.body,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = TextGray,
                    lineHeight = 22.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(vertical = 20.dp)
        ) {
            repeat(pages.size) { i ->
                val isSelected = pager.currentPage == i
                Box(
                    Modifier
                        .height(8.dp)
                        .width(if (isSelected) 24.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) Primary else Color(0xFFCBD5E1))
                )
            }
        }
        PrimaryButton("Get Started", onGetStarted, Modifier.fillMaxWidth())
        Row(
            Modifier.padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Already have an account?", fontSize = 14.sp, color = TextGray)
            TextButton(onClick = onLogin) {
                Text("Log In", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Primary)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    LostFoundTheme {
        WelcomeScreen(onGetStarted = {}, onLogin = {})
    }
}
