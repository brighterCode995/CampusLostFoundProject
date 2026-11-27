package com.campus.lostfound.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.campus.lostfound.data.model.Item
import com.campus.lostfound.data.model.ItemStatus
import com.campus.lostfound.data.model.ItemType
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*
import com.campus.lostfound.viewmodel.MainViewModel

@Composable
fun DetailsScreen(vm: MainViewModel, id: Long, onBack: () -> Unit, onUpdateStatus: (Long) -> Unit) {
    val tick by vm.refresh.collectAsState()
    val user by vm.user.collectAsState()
    val item by produceState<Item?>(null, id, tick) { value = vm.getItem(id) }
    val context = LocalContext.current

    val it = item
    if (it == null) {
        Box(Modifier.fillMaxSize().background(ScreenBg)) {
            CircularProgressIndicator(Modifier.align(Alignment.Center), color = Primary)
        }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            // Hero Image Header
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF4F46E5), Color(0xFF3B82F6)))
                    )
            ) {
                if (it.imageUri != null) {
                    AsyncImage(it.imageUri, it.name, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.4f), Color.Transparent, Color.Black.copy(alpha = 0.6f)))
                            )
                    )
                } else {
                    Icon(
                        categoryIcon(it.category), null,
                        Modifier
                            .size(96.dp)
                            .align(Alignment.Center),
                        tint = Color.White.copy(alpha = 0.8f)
                    )
                }

                // Floating Back Button
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.TopStart)
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.4f))
                ) {
                    Icon(Icons.AutoMirrored.Outlined.ArrowBack, "Back", tint = Color.White, modifier = Modifier.size(20.dp))
                }

                // Floating Status Badge
                Box(
                    Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                ) {
                    StatusChip(it.status)
                }
            }

            // Main Content Details Card
            Card(
                Modifier
                    .fillMaxWidth()
                    .offset(y = (-16).dp)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(it.name, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextDark)

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Primary.copy(alpha = 0.1f)
                        ) {
                            Text(
                                it.category,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Primary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        MetaRow(Icons.Outlined.LocationOn, it.location, 13)
                        MetaRow(Icons.Outlined.CalendarToday, it.date, 13)
                    }

                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    Text("Description", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                    Text(it.description, fontSize = 14.sp, color = TextGray, lineHeight = 22.sp)

                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    // Reporter Section Card
                    Text("Reported by", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextHint)
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFFF8FAFC))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Avatar(name = it.reporterName, size = 48.dp)
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(it.reporterName, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                            Text(it.reporterPhone, fontSize = 13.sp, color = TextGray)
                        }
                    }
                }
            }
        }

        // Bottom Action Bar
        Surface(
            color = Color.White,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, Color(0xFFF1F5F9))
        ) {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PrimaryButton("Contact Reporter", onClick = {
                    val number = it.reporterPhone.filter { c -> c.isDigit() || c == '+' }
                    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))
                }, Modifier.weight(1f))

                if (user?.id == it.reporterId) {
                    PrimaryButton("Update Status", onClick = { onUpdateStatus(it.id) }, Modifier.weight(1f), outlined = true)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview() {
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
                    .background(Primary)
            )
        }
    }
}
