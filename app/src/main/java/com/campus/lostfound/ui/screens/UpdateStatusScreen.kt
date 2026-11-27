package com.campus.lostfound.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campus.lostfound.data.model.*
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*
import com.campus.lostfound.viewmodel.MainViewModel

@Composable
fun UpdateStatusScreen(vm: MainViewModel, id: Long, onBack: () -> Unit) {
    val item by produceState<Item?>(null, id) { value = vm.getItem(id) }
    val it = item

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("Update Item Status", onBack)
        if (it == null) {
            Box(Modifier.fillMaxSize()) { CircularProgressIndicator(Modifier.align(Alignment.Center), color = Primary) }
            return@Column
        }

        var selected by remember(it.id) { mutableStateOf(it.status) }
        val options = listOf(if (it.type == ItemType.LOST) ItemStatus.LOST else ItemStatus.FOUND, ItemStatus.RECOVERED)

        Column(Modifier.padding(16.dp)) {
            // Item Summary Card
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    ItemThumb(it, 72.dp)
                    Spacer(Modifier.width(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(it.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                        Text(it.category, fontSize = 12.sp, color = Primary, fontWeight = FontWeight.Medium)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            MetaRow(Icons.Outlined.LocationOn, it.location)
                            MetaRow(Icons.Outlined.CalendarToday, it.date)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("Select New Status", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
            Text("Update status when the item is recovered or safely returned", fontSize = 13.sp, color = TextGray)
            Spacer(Modifier.height(12.dp))

            options.forEach { s ->
                val isSelected = selected == s
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .selectable(selected = isSelected, role = Role.RadioButton, onClick = { selected = s }),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = if (isSelected) Color.White else Color(0xFFF8FAFC)),
                    border = BorderStroke(1.5.dp, if (isSelected) Primary else Color(0xFFE2E8F0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 2.dp else 0.dp)
                ) {
                    Row(
                        Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected, onClick = null,
                            colors = RadioButtonDefaults.colors(selectedColor = Primary)
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(s.label, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                            Text(
                                if (s == ItemStatus.RECOVERED) "Item is successfully recovered / back with owner"
                                else "Item is active and currently unresolved",
                                fontSize = 12.sp, color = TextGray
                            )
                        }
                        StatusChip(s)
                    }
                }
            }

            Spacer(Modifier.height(28.dp))
            PrimaryButton(
                "Save Status",
                onClick = { vm.updateStatus(it.id, selected, onBack) },
                modifier = Modifier.fillMaxWidth(),
                enabled = selected != it.status
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UpdateStatusScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
        ) {
            ScreenTopBar("Update Item Status", null)
        }
    }
}
