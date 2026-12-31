package com.navily.music.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Luma Music Design System — exact tokens ported from Luma-Music (iOS/SwiftUI).
 * Source: Luma/DesignSystem/LumaColors.swift, LumaSpacing.swift, LumaTypography.swift
 * and Assets.xcassets color sets.
 */
object LumaDesign {

    // MARK: - Colors (from Assets.xcassets)

    /** LumaAccent — #0A84FF, same in light and dark. */
    val Accent = Color(0xFF0A84FF)

    /** LumaAccentBackground — light #EAF5FD / dark #0E2233 */
    val AccentBackgroundLight = Color(0xFFEAF5FD)
    val AccentBackgroundDark = Color(0xFF0E2233)

    /** LumaBackgroundPrimary — light #F5F7FF / dark #0F1420 */
    val BackgroundPrimaryLight = Color(0xFFF5F7FF)
    val BackgroundPrimaryDark = Color(0xFF0F1420)

    /** LumaBackgroundSecondary — light #ECF0FB / dark #141B2A */
    val BackgroundSecondaryLight = Color(0xFFECF0FB)
    val BackgroundSecondaryDark = Color(0xFF141B2A)

    /** LumaBackgroundTertiary — light #FFFFFF / dark #1B2335 */
    val BackgroundTertiaryLight = Color(0xFFFFFFFF)
    val BackgroundTertiaryDark = Color(0xFF1B2335)

    /** LumaBorder — #37A0EC at 18% (light) / 22% (dark) */
    val BorderLight = Color(0x2E37A0EC)
    val BorderDark = Color(0x3837A0EC)

    /** LumaSeparator — #37A0EC at 12% (light) / 15% (dark) */
    val SeparatorLight = Color(0x1F37A0EC)
    val SeparatorDark = Color(0x2637A0EC)

    /** LumaAccentForeground — light #1B55B8 / dark #8FC0FF */
    val AccentForegroundLight = Color(0xFF1B55B8)
    val AccentForegroundDark = Color(0xFF8FC0FF)

    /** LumaAccentSecondary — light #7FA8F5 / dark #78B4FF */
    val AccentSecondaryLight = Color(0xFF7FA8F5)
    val AccentSecondaryDark = Color(0xFF78B4FF)

    /** LumaAccentText — light #FFFFFF / dark #000000 */
    val AccentTextLight = Color(0xFFFFFFFF)
    val AccentTextDark = Color(0xFF000000)

    // MARK: - Spacing (4pt grid, from LumaSpacing.swift)

    val SpacingXs = 4.dp
    val SpacingS = 8.dp
    val SpacingM = 12.dp
    val SpacingL = 16.dp
    val SpacingXl = 20.dp
    val SpacingXxl = 24.dp
    val SpacingXXxl = 32.dp
    val SpacingXxxl = 48.dp

    // MARK: - Corner radius (from LumaCornerRadius)

    val CornerXs = 4.dp
    val CornerS = 6.dp
    val CornerStandard = 8.dp
    val CornerLarge = 12.dp
    val CornerHero = 20.dp

    // MARK: - Typography (from LumaTypography.swift)
    // SF Pro Rounded for headings, SF Pro for body.
    // On Android we use the system font; sizes match the iOS points.

    val TextCellTitle = 17.sp
    val TextCaption = 12.sp
    val TextBody = 17.sp
    val TextSectionTitle = 17.sp
    val TextDetailTitle = 22.sp
    val TextFootnote = 13.sp

    // MARK: - Glass effect (from GlassButtonModifier.swift)

    /** Frosted tint: Color.primary.opacity(0.20) — white frost on dark, dark frost on light. */
    fun glassTint(isDark: Boolean): Color =
        if (isDark) Color.White.copy(alpha = 0.20f) else Color.Black.copy(alpha = 0.20f)

    /** Border for glass elements in dark mode. */
    val GlassBorderDark = Color.White.copy(alpha = 0.18f)
    val GlassBorderLight = Color.Black.copy(alpha = 0.18f)

    // MARK: - Layout constants

    /** HIG-sized tap target for circular buttons. */
    val GlassButtonSize = 44.dp

    /** Mini player bottom margin. */
    val MiniPlayerBottomMargin = 56.dp

    /** Settings row minimum height. */
    val SettingsRowMinHeight = 54.dp
}
