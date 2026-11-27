package com.campus.lostfound.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Notes
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.campus.lostfound.data.model.ItemType
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*
import com.campus.lostfound.viewmodel.MainViewModel

@Composable
fun ReportScreen(vm: MainViewModel, initialType: ItemType, onBack: () -> Unit, onSubmitted: () -> Unit) {
    var type by remember(initialType) { mutableStateOf(initialType) }
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var image by remember { mutableStateOf<String?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var submitting by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) image = uri.toString()
    }
    val dateLabel = if (type == ItemType.LOST) "Date Lost" else "Date Found"

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar(if (type == ItemType.LOST) "Report Lost Item" else "Report Found Item", onBack)

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            TypeToggle(type) { type = it }
            Spacer(Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    FormLabel("Item Name *")
                    AppTextField(name, { name = it }, if (type == ItemType.LOST) "e.g. Black Leather Wallet" else "e.g. Wireless Earbuds", leadingIcon = Icons.Outlined.Inventory)

                    FormLabel("Category *")
                    DropdownField(category, "Select category", categories, { category = it }, Icons.Outlined.Category)

                    FormLabel("Description *")
                    AppTextField(
                        description, { description = it }, "Provide details (brand, color, unique marks)",
                        singleLine = false, minLines = 3, leadingIcon = Icons.AutoMirrored.Outlined.Notes
                    )

                    FormLabel("Location *")
                    DropdownField(location, "Select campus location", campusLocations, { location = it }, Icons.Outlined.LocationOn)

                    FormLabel("$dateLabel *")
                    DateField(date, "Select date") { date = it }

                    FormLabel("Photo Attachment (optional)")
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .dashedBorder(Primary, 14.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFF8FAFC))
                            .clickable { picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        contentAlignment = Alignment.Center
                    ) {
                        if (image != null) {
                            Box(Modifier.fillMaxSize()) {
                                AsyncImage(image, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                                IconButton(
                                    onClick = { image = null },
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(6.dp)
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(Color.Black.copy(alpha = 0.6f))
                                ) {
                                    Icon(Icons.Outlined.Close, "Remove photo", tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                            }
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(Primary.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Outlined.AddAPhoto, null, tint = Primary, modifier = Modifier.size(20.dp))
                                }
                                Spacer(Modifier.height(8.dp))
                                Text("Tap to attach image", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Primary)
                                Text("PNG, JPG up to 10MB", fontSize = 11.sp, color = TextHint)
                            }
                        }
                    }

                    error?.let { Text(it, color = LostRed, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 10.dp)) }

                    Spacer(Modifier.height(24.dp))
                    PrimaryButton("Submit Report", onClick = {
                        if (name.isBlank() || category.isBlank() || description.isBlank() || location.isBlank() || date.isBlank()) {
                            error = "Please complete all required fields"; return@PrimaryButton
                        }
                        submitting = true
                        vm.submitItem(type, name, category, description, location, date, image) {
                            submitting = false
                            Toast.makeText(context, "${type.label} item reported successfully", Toast.LENGTH_SHORT).show()
                            onSubmitted()
                        }
                    }, Modifier.fillMaxWidth(), enabled = !submitting, loading = submitting)
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReportScreenPreview() {
    LostFoundTheme {
        Column(
            Modifier
                .fillMaxSize()
                .background(ScreenBg)
        ) {
            ScreenTopBar("Report Lost Item", null)
            TypeToggle(ItemType.LOST) {}
        }
    }
}
