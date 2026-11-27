package com.campus.lostfound.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
fun SearchScreen(vm: MainViewModel, onBack: () -> Unit, onItem: (Long) -> Unit) {
    val query by vm.query.collectAsState()
    val filter by vm.filter.collectAsState()
    val results by vm.searchResults.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("Search Items", onBack)

        // Search Input Bar
        Row(
            Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppTextField(
                query, { vm.query.value = it }, "Search by name, category, description...",
                modifier = Modifier.weight(1f), leadingIcon = Icons.Outlined.Search
            )
            if (query.isNotEmpty() || filter != null) {
                Spacer(Modifier.width(8.dp))
                IconButton(
                    onClick = { vm.query.value = ""; vm.filter.value = null },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Outlined.Clear, "Clear filters", tint = TextDark)
                }
            }
        }

        // Horizontal Type Filters (All, Lost, Found)
        Row(
            Modifier
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = filter == null,
                onClick = { vm.filter.value = null },
                label = { Text("All Items", fontWeight = if (filter == null) FontWeight.Bold else FontWeight.Medium) },
                colors = chipColors(),
                shape = RoundedCornerShape(12.dp)
            )
            ItemType.entries.forEach { t ->
                val isSel = filter == t
                FilterChip(
                    selected = isSel,
                    onClick = { vm.filter.value = t },
                    label = { Text(t.label, fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium) },
                    colors = chipColors(),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

        // Horizontal Categories Scroll Bar
        Row(
            Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { cat ->
                val isSelected = query.equals(cat, ignoreCase = true)
                Surface(
                    onClick = { vm.query.value = if (isSelected) "" else cat },
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) Primary else Color.White,
                    border = BorderStroke(1.dp, if (isSelected) Primary else Color(0xFFE2E8F0)),
                    shadowElevation = if (isSelected) 2.dp else 0.dp
                ) {
                    Row(
                        Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            categoryIcon(cat), null,
                            modifier = Modifier.size(14.dp),
                            tint = if (isSelected) Color.White else TextGray
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            cat,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else TextDark
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // Results Header
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("${results.size} items found", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextGray)
        }

        if (results.isEmpty()) {
            EmptyState("No matching items found. Try different search terms or category.")
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(results, key = { it.id }) { item ->
                    ItemRow(item) { onItem(item.id) }
                }
            }
        }
    }
}

@Composable
private fun chipColors() = FilterChipDefaults.filterChipColors(
    selectedContainerColor = Primary,
    selectedLabelColor = Color.White,
    containerColor = Color.White,
    labelColor = TextGray
)

@Preview(showBackground = true)
@Composable
fun SearchScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
        ) {
            ScreenTopBar("Search Items", null)
            ItemRow(
                Item(
                    id = 1, name = "Blue Backpack", category = "Bags",
                    description = "Contains books", location = "Engineering Block", date = "14 Oct 2024",
                    type = ItemType.FOUND, status = ItemStatus.FOUND, reporterId = 2
                ),
                onClick = {}
            )
        }
    }
}
