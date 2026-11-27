package com.campus.lostfound.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campus.lostfound.data.model.Item
import com.campus.lostfound.data.model.ItemStatus
import com.campus.lostfound.data.model.ItemType
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*
import com.campus.lostfound.viewmodel.MainViewModel

@Composable
fun HomeScreen(
    vm: MainViewModel,
    onSearch: () -> Unit,
    onReport: (ItemType) -> Unit
) {
    val user by vm.user.collectAsState()
    val searchResults by vm.searchResults.collectAsState()
    val fullName = user?.fullName ?: "Student"
    val firstName = fullName.substringBefore(' ')

    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var showNotificationsDialog by remember { mutableStateOf(false) }

    val filteredItems = remember(searchResults, selectedCategory) {
        if (selectedCategory == null) searchResults else searchResults.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    val lostCount = searchResults.count { it.type == ItemType.LOST && it.status == ItemStatus.LOST }
    val foundCount = searchResults.count { it.type == ItemType.FOUND && it.status == ItemStatus.FOUND }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        // Gradient Top Header
        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF4F46E5), Color(0xFF3B82F6)))
                )
                .padding(horizontal = 20.dp)
                .padding(top = 20.dp, bottom = 24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar(name = fullName, size = 44.dp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Welcome back 👋", color = Color.White.copy(alpha = 0.85f), fontSize = 13.sp)
                    Text(firstName, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
                Box(
                    Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f))
                        .clickable { showNotificationsDialog = true },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Notifications, "Notifications", tint = Color.White, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(Modifier.height(18.dp))
            // Search Bar Button Trigger
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onSearch),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Row(
                    Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.Search, null, tint = Primary)
                    Spacer(Modifier.width(10.dp))
                    Text("Search items on campus...", color = TextHint, fontSize = 14.sp)
                }
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Streamlined Quick Action Hero Section (Redundancy Removed)
            item {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Report Item", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ActionTile(
                        title = "Report Lost",
                        subtitle = "I lost an item",
                        icon = Icons.Outlined.SearchOff,
                        accentGradient = listOf(Color(0xFFEF4444), Color(0xFFF87171)),
                        modifier = Modifier.weight(1f)
                    ) { onReport(ItemType.LOST) }

                    ActionTile(
                        title = "Report Found",
                        subtitle = "I found an item",
                        icon = Icons.Outlined.CheckCircle,
                        accentGradient = listOf(Color(0xFF10B981), Color(0xFF34D399)),
                        modifier = Modifier.weight(1f)
                    ) { onReport(ItemType.FOUND) }
                }
            }

            // Campus Overview & Quick Stats Pill
            item {
                Card(
                    Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    border = BorderStroke(1.dp, Color(0xFFF1F5F9))
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatItem(count = lostCount, label = "Active Lost", color = LostRed)
                        VerticalDivider(Modifier.height(30.dp), color = Color(0xFFF1F5F9))
                        StatItem(count = foundCount, label = "Active Found", color = FoundGreen)
                        VerticalDivider(Modifier.height(30.dp), color = Color(0xFFF1F5F9))
                        StatItem(count = searchResults.size, label = "Total Posted", color = Primary)
                    }
                }
            }

            // Category Filter Pills for Direct Home Filtering
            item {
                Column {
                    Text("Categories", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Spacer(Modifier.height(10.dp))
                    Row(
                        Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            onClick = { selectedCategory = null },
                            shape = RoundedCornerShape(20.dp),
                            color = if (selectedCategory == null) Primary else Color.White,
                            border = BorderStroke(1.dp, if (selectedCategory == null) Primary else Color(0xFFE2E8F0))
                        ) {
                            Text(
                                "All Items",
                                fontSize = 12.sp,
                                fontWeight = if (selectedCategory == null) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedCategory == null) Color.White else TextDark,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                        categories.forEach { cat ->
                            val isSel = selectedCategory.equals(cat, ignoreCase = true)
                            Surface(
                                onClick = { selectedCategory = if (isSel) null else cat },
                                shape = RoundedCornerShape(20.dp),
                                color = if (isSel) Primary else Color.White,
                                border = BorderStroke(1.dp, if (isSel) Primary else Color(0xFFE2E8F0))
                            ) {
                                Row(
                                    Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        categoryIcon(cat), null,
                                        modifier = Modifier.size(14.dp),
                                        tint = if (isSel) Color.White else TextGray
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        cat,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSel) Color.White else TextDark
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Recent Items Feed Header
            item {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        if (selectedCategory == null) "Recent Campus Reports" else "$selectedCategory Reports",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    TextButton(onClick = onSearch) {
                        Text("View All", fontSize = 13.sp, color = Primary, fontWeight = FontWeight.Bold)
                    }
                }
            }

            if (filteredItems.isEmpty()) {
                item { EmptyState("No items found in this category. Try selecting another filter or report a new item!") }
            } else {
                items(filteredItems.take(6), key = { it.id }) { item ->
                    ItemRow(item, onClick = onSearch)
                }
            }
        }
    }

    if (showNotificationsDialog) {
        AlertDialog(
            onDismissRequest = { showNotificationsDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Notifications, null, tint = Primary)
                    Spacer(Modifier.width(8.dp))
                    Text("Notifications & Announcements", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    NotificationItem(
                        title = "Welcome to Campus Lost & Found!",
                        time = "Just now",
                        message = "Easily report lost or found items and connect with fellow students on campus."
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    NotificationItem(
                        title = "Safety Reminder",
                        time = "1 hour ago",
                        message = "Always verify item details with the owner before handing over valuable belongings."
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showNotificationsDialog = false }) {
                    Text("Close", fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun StatItem(count: Int, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(count.toString(), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = color)
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = TextGray)
    }
}

@Composable
private fun NotificationItem(title: String, time: String, message: String) {
    Column {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextDark)
            Text(time, fontSize = 11.sp, color = TextHint)
        }
        Spacer(Modifier.height(4.dp))
        Text(message, fontSize = 12.sp, color = TextGray, lineHeight = 17.sp)
    }
}

@Composable
private fun ActionTile(
    title: String, subtitle: String, icon: ImageVector, accentGradient: List<Color>,
    modifier: Modifier, onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(115.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFF1F5F9))
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(accentGradient)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = Color.White, modifier = Modifier.size(22.dp))
            }
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
                Text(subtitle, fontSize = 11.sp, color = TextGray)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF4F46E5), Color(0xFF3B82F6)))
                    )
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Avatar(name = "Alex Johnson", size = 44.dp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Welcome back 👋", color = Color.White.copy(alpha = 0.85f), fontSize = 13.sp)
                        Text("Alex", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            ItemRow(
                Item(
                    id = 1,
                    name = "MacBook Pro M2",
                    category = "Electronics",
                    description = "Silver 14 inch lost near Library",
                    location = "Library",
                    date = "12 Oct 2024",
                    type = ItemType.LOST,
                    status = ItemStatus.LOST,
                    reporterId = 1
                ),
                onClick = {}
            )
        }
    }
}
