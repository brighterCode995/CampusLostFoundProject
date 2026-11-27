package com.campus.lostfound.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.campus.lostfound.data.model.*
import com.campus.lostfound.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

val categories = listOf("Electronics", "Bags", "Wallets", "Books", "Keys", "Clothing", "ID Cards", "Other")
val campusLocations = listOf("Library", "Engineering Block", "Cafeteria", "Lecture Hall",
    "Hostel", "Sports Ground", "Admin Block", "Other")

fun categoryIcon(c: String): ImageVector = when (c) {
    "Electronics" -> Icons.Outlined.PhoneAndroid
    "Bags" -> Icons.Outlined.Work
    "Wallets" -> Icons.Outlined.AccountBalanceWallet
    "Books" -> Icons.Outlined.MenuBook
    "Keys" -> Icons.Outlined.VpnKey
    "Clothing" -> Icons.Outlined.Checkroom
    "ID Cards" -> Icons.Outlined.Badge
    else -> Icons.Outlined.Inventory2
}

@Composable
fun fieldColors() = OutlinedTextFieldDefaults.colors(
    unfocusedBorderColor = Border,
    focusedBorderColor = Primary,
    unfocusedContainerColor = Color(0xFFF8FAFC),
    focusedContainerColor = Color.White,
    unfocusedLeadingIconColor = TextGray,
    focusedLeadingIconColor = Primary
)

@Composable
fun AppTextField(
    value: String, onValueChange: (String) -> Unit, placeholder: String,
    modifier: Modifier = Modifier, leadingIcon: ImageVector? = null,
    isPassword: Boolean = false, keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true, minLines: Int = 1, enabled: Boolean = true
) {
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        placeholder = { Text(placeholder, fontSize = 13.sp, color = TextHint) },
        leadingIcon = if (leadingIcon != null) ({ Icon(leadingIcon, null, tint = TextGray) }) else null,
        trailingIcon = if (isPassword) ({
            IconButton(onClick = { visible = !visible }) {
                Icon(if (visible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff, null, tint = TextGray)
            }
        }) else null,
        visualTransformation = if (isPassword && !visible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = if (isPassword) KeyboardType.Password else keyboardType),
        singleLine = singleLine, minLines = minLines,
        shape = RoundedCornerShape(12.dp), colors = fieldColors()
    )
}

@Composable
fun PrimaryButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier,
    enabled: Boolean = true, outlined: Boolean = false, loading: Boolean = false
) {
    if (outlined) {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier.height(50.dp),
            enabled = enabled && !loading,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.5.dp, Primary),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Primary)
        ) {
            if (loading) {
                CircularProgressIndicator(Modifier.size(20.dp), color = Primary, strokeWidth = 2.dp)
            } else {
                Text(text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    } else {
        Button(
            onClick = onClick,
            modifier = modifier.height(50.dp).shadow(4.dp, RoundedCornerShape(14.dp), spotColor = Primary.copy(alpha = 0.3f)),
            enabled = enabled && !loading,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Primary, disabledContainerColor = Primary.copy(alpha = 0.5f))
        ) {
            if (loading) {
                CircularProgressIndicator(Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
            } else {
                Text(text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
    }
}

@Composable
fun ScreenTopBar(title: String, onBack: (() -> Unit)?, trailing: @Composable () -> Unit = {}) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9))
            ) {
                Icon(Icons.AutoMirrored.Outlined.ArrowBack, "Back", tint = TextDark, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
        }
        Text(title, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = TextDark, modifier = Modifier.weight(1f))
        trailing()
    }
}

@Composable
fun FormLabel(text: String) =
    Text(
        text, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark,
        modifier = Modifier.padding(top = 16.dp, bottom = 6.dp)
    )

@Composable
fun TypeToggle(selected: ItemType, onSelect: (ItemType) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF1F5F9))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        ItemType.entries.forEach { t ->
            val sel = t == selected
            val bgGradient = if (t == ItemType.LOST) {
                Brush.horizontalGradient(listOf(Color(0xFFEF4444), Color(0xFFF87171)))
            } else {
                Brush.horizontalGradient(listOf(Color(0xFF10B981), Color(0xFF34D399)))
            }
            Box(
                Modifier
                    .weight(1f)
                    .height(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .then(if (sel) Modifier.background(bgGradient) else Modifier.background(Color.Transparent))
                    .clickable { onSelect(t) },
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    Icon(
                        if (t == ItemType.LOST) Icons.Outlined.SearchOff else Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = if (sel) Color.White else TextGray,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        t.label,
                        color = if (sel) Color.White else TextGray,
                        fontWeight = if (sel) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun StatusChip(status: ItemStatus) {
    val (bgColor, textColor, label) = when (status) {
        ItemStatus.LOST -> Triple(LostRedBg, LostRed, "Lost")
        ItemStatus.FOUND -> Triple(FoundGreenBg, FoundGreen, "Found")
        ItemStatus.RECOVERED -> Triple(RecoveredIndigoBg, RecoveredIndigo, "Recovered")
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Box(
            Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(textColor)
        )
        Spacer(Modifier.width(6.dp))
        Text(label, color = textColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ItemThumb(item: Item, size: Dp = 64.dp) {
    Box(
        Modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFEEF2FF)),
        contentAlignment = Alignment.Center
    ) {
        if (item.imageUri != null) {
            AsyncImage(item.imageUri, item.name, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        } else {
            Icon(categoryIcon(item.category), null, tint = Primary, modifier = Modifier.size(size * 0.45f))
        }
    }
}

@Composable
fun MetaRow(icon: ImageVector, text: String, size: Int = 12) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, Modifier.size(14.dp), tint = TextGray)
        Spacer(Modifier.width(4.dp))
        Text(text, fontSize = size.sp, color = TextGray, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
fun ItemRow(item: Item, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, Color(0xFFF1F5F9))
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            ItemThumb(item, 64.dp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        item.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark,
                        maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f, false)
                    )
                    Spacer(Modifier.width(8.dp))
                    StatusChip(item.status)
                }
                Text(item.category, fontSize = 12.sp, color = Primary, fontWeight = FontWeight.Medium)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetaRow(Icons.Outlined.LocationOn, item.location, 12)
                    MetaRow(Icons.Outlined.CalendarToday, item.date, 12)
                }
            }
            Spacer(Modifier.width(6.dp))
            Icon(Icons.Outlined.ChevronRight, null, tint = TextHint, modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
fun EmptyState(message: String) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(36.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.SearchOff, null, Modifier.size(36.dp), tint = TextHint)
            }
            Spacer(Modifier.height(14.dp))
            Text(message, color = TextGray, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

fun Modifier.dashedBorder(color: Color = Color(0xFFCBD5E1), radius: Dp = 14.dp) = drawBehind {
    drawRoundRect(
        color, cornerRadius = CornerRadius(radius.toPx()),
        style = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f)))
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    value: String, placeholder: String, options: List<String>,
    onSelect: (String) -> Unit, leadingIcon: ImageVector? = null
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded, { expanded = it }) {
        OutlinedTextField(
            value = value, onValueChange = {}, readOnly = true,
            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
            placeholder = { Text(placeholder, fontSize = 13.sp, color = TextHint) },
            leadingIcon = if (leadingIcon != null) ({ Icon(leadingIcon, null, tint = TextGray) }) else null,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            shape = RoundedCornerShape(12.dp), colors = fieldColors()
        )
        ExposedDropdownMenu(expanded, { expanded = false }) {
            options.forEach { o -> DropdownMenuItem(text = { Text(o) }, onClick = { onSelect(o); expanded = false }) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateField(value: String, placeholder: String, onPick: (String) -> Unit) {
    var show by remember { mutableStateOf(false) }
    Box {
        OutlinedTextField(
            value = value, onValueChange = {}, enabled = false, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, fontSize = 13.sp, color = TextHint) },
            leadingIcon = { Icon(Icons.Outlined.CalendarToday, null) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = TextDark, disabledBorderColor = Border,
                disabledLeadingIconColor = TextGray, disabledContainerColor = Color(0xFFF8FAFC),
                disabledPlaceholderColor = TextHint
            )
        )
        Box(Modifier.matchParentSize().clickable { show = true })
    }
    if (show) {
        val state = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { show = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let {
                        val f = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                            .apply { timeZone = TimeZone.getTimeZone("UTC") }
                        onPick(f.format(it))
                    }
                    show = false
                }) { Text("OK", fontWeight = FontWeight.Bold) }
            },
            dismissButton = { TextButton(onClick = { show = false }) { Text("Cancel") } }
        ) { DatePicker(state) }
    }
}

@Composable
fun Avatar(name: String = "", size: Dp = 44.dp) {
    val initial = name.firstOrNull()?.uppercase() ?: ""
    Box(
        Modifier
            .size(size)
            .clip(CircleShape)
            .background(
                Brush.linearGradient(listOf(Color(0xFF4F46E5), Color(0xFF818CF8)))
            ),
        contentAlignment = Alignment.Center
    ) {
        if (initial.isNotEmpty()) {
            Text(initial, color = Color.White, fontSize = (size.value * 0.45f).sp, fontWeight = FontWeight.Bold)
        } else {
            Icon(Icons.Outlined.Person, null, Modifier.size(size * 0.55f), tint = Color.White)
        }
    }
}
