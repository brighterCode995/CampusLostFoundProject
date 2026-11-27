package com.campus.lostfound.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campus.lostfound.ui.components.*
import com.campus.lostfound.ui.theme.*

private data class FaqItem(val question: String, val answer: String)

private val faqList = listOf(
    FaqItem(
        "How do I report a lost item?",
        "Tap 'Report Lost' from the home screen or navigation bar. Fill in the item name, category, location where you lost it, date, and description. Adding a clear description helps others identify it."
    ),
    FaqItem(
        "What happens when I report a found item?",
        "When you post a found item, it becomes searchable by all campus students. Anyone who lost that item can contact you directly using the phone number linked to your profile."
    ),
    FaqItem(
        "How do I claim my item from someone?",
        "Open the item details, tap 'Contact Reporter' to call or reach out. Be prepared to verify ownership with unique identifying features, receipts, or photos."
    ),
    FaqItem(
        "How do I mark an item as recovered?",
        "Go to 'My Reports' from your profile or bottom navigation, tap the item you reported, select 'Update Status', and change its status to 'Recovered'."
    ),
    FaqItem(
        "Where is the campus Lost & Found physical office?",
        "The physical office is located at the Main Administration Building, Room 102. Operating hours are Monday - Friday, 8:00 AM to 4:30 PM."
    )
)

@Composable
fun HelpSupportScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var showFeedbackDialog by remember { mutableStateOf(false) }
    var expandedFaqIndex by remember { mutableStateOf<Int?>(null) }

    Column(
        Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        ScreenTopBar("Help & Support", onBack)

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Quick Contact Options Header
            Text("Need Assistance?", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextHint)
            Spacer(Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SupportActionTile(
                    title = "Call Security",
                    subtitle = "+265 999 123 456",
                    icon = Icons.Outlined.Call,
                    accent = Primary,
                    modifier = Modifier.weight(1f)
                ) {
                    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+265999123456")))
                }

                SupportActionTile(
                    title = "Email Support",
                    subtitle = "support@campus.ac.mw",
                    icon = Icons.Outlined.Email,
                    accent = Color(0xFF10B981),
                    modifier = Modifier.weight(1f)
                ) {
                    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:support@campus.ac.mw")).apply {
                        putExtra(Intent.EXTRA_SUBJECT, "Campus Lost & Found Support Inquiry")
                    }
                    context.startActivity(Intent.createChooser(intent, "Send Email"))
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("Frequently Asked Questions", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextHint)
            Spacer(Modifier.height(8.dp))

            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    faqList.forEachIndexed { index, faq ->
                        val isExpanded = expandedFaqIndex == index
                        FaqRow(
                            faq = faq,
                            isExpanded = isExpanded,
                            onClick = { expandedFaqIndex = if (isExpanded) null else index }
                        )
                        if (index < faqList.lastIndex) {
                            HorizontalDivider(color = Color(0xFFF1F5F9))
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Submit Feedback Card
            Card(
                Modifier
                    .fillMaxWidth()
                    .clickable { showFeedbackDialog = true },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Primary.copy(alpha = 0.3f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Primary.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.RateReview, null, tint = Primary, modifier = Modifier.size(22.dp))
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Send Support Query or Feedback", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
                        Text("Have a question not listed here? Let us know.", fontSize = 12.sp, color = TextGray)
                    }
                    Icon(Icons.Outlined.ChevronRight, null, tint = TextHint)
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }

    if (showFeedbackDialog) {
        var queryText by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showFeedbackDialog = false },
            title = { Text("Submit Query", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Describe your issue or question in detail:", fontSize = 13.sp, color = TextGray)
                    AppTextField(
                        value = queryText,
                        onValueChange = { queryText = it },
                        placeholder = "Type your query here...",
                        singleLine = false,
                        minLines = 3
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = queryText.isNotBlank(),
                    onClick = {
                        Toast.makeText(context, "Query submitted! Our support team will reach out to your registered contact.", Toast.LENGTH_LONG).show()
                        showFeedbackDialog = false
                    }
                ) {
                    Text("Submit", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showFeedbackDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun SupportActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(100.dp)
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
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = accent, modifier = Modifier.size(20.dp))
            }
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextDark)
                Text(subtitle, fontSize = 11.sp, color = TextGray)
            }
        }
    }
}

@Composable
private fun FaqRow(faq: FaqItem, isExpanded: Boolean, onClick: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                faq.question,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = TextDark,
                modifier = Modifier.weight(1f)
            )
            Icon(
                if (isExpanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                contentDescription = null,
                tint = TextHint
            )
        }
        AnimatedVisibility(visible = isExpanded) {
            Column {
                Spacer(Modifier.height(8.dp))
                Text(faq.answer, fontSize = 13.sp, color = TextGray, lineHeight = 20.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HelpSupportScreenPreview() {
    LostFoundTheme {
        Column(Modifier.fillMaxSize().background(ScreenBg)) {
            ScreenTopBar("Help & Support", null)
        }
    }
}
