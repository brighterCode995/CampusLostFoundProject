package com.campus.lostfound.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Primary = Color(0xFF4F46E5)
val PrimaryVariant = Color(0xFF4338CA)
val Secondary = Color(0xFF0EA5E9)

val LostRed = Color(0xFFEF4444)
val LostRedBg = Color(0xFFFEE2E2)

val FoundGreen = Color(0xFF10B981)
val FoundGreenBg = Color(0xFFD1FAE5)

val RecoveredIndigo = Color(0xFF6366F1)
val RecoveredIndigoBg = Color(0xFFE0E7FF)

val TextDark = Color(0xFF0F172A)
val TextGray = Color(0xFF64748B)
val TextHint = Color(0xFF94A3B8)

val Border = Color(0xFFE2E8F0)
val ScreenBg = Color(0xFFF8FAFC)
val SurfaceCard = Color(0xFFFFFFFF)

val TilePink = Color(0xFFFEF2F2)
val TileGreen = Color(0xFFECFDF5)
val TilePurple = Color(0xFFEEF2FF)
val TileOrange = Color(0xFFFFF7ED)

val Orange = Color(0xFFF97316)
val Purple = Color(0xFF8B5CF6)

@Composable
fun LostFoundTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Primary,
            onPrimary = Color.White,
            secondary = Secondary,
            onSecondary = Color.White,
            background = ScreenBg,
            onBackground = TextDark,
            surface = SurfaceCard,
            onSurface = TextDark,
            outline = Border,
            surfaceVariant = Color(0xFFF1F5F9),
            onSurfaceVariant = TextGray
        ),
        content = content
    )
}
