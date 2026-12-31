package com.navily.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.navily.music.ui.theme.LumaDesign

/**
 * Liquid Glass effect modifiers inspired by Luma Music / iOS 26 design.
 *
 * Uses a frosted-glass approximation: semi-transparent tint + subtle border + shadow.
 * For true backdrop blur/refraction, the AndroidLiquidGlass (backdrop) library
 * requires a LayerBackdrop to be set up at the screen level with content marked
 * via Modifier.layerBackdrop(). This simplified version works out of the box.
 */

/**
 * Circular liquid glass button (44dp touch target, HIG-compliant).
 * Frosted tint adapts to light/dark mode like Luma's GlassButtonModifier.
 */
@Composable
fun Modifier.liquidGlassCircle(
    size: Dp = LumaDesign.GlassButtonSize,
    isDark: Boolean = true,
    tint: Color? = null
): Modifier {
    val resolvedTint = tint ?: LumaDesign.glassTint(isDark)
    val borderColor = if (isDark) LumaDesign.GlassBorderDark else LumaDesign.GlassBorderLight
    return this
        .size(size)
        .shadow(2.dp, CircleShape, clip = false)
        .background(resolvedTint, CircleShape)
        .border(0.5.dp, borderColor, CircleShape)
}

/**
 * Capsule-shaped liquid glass control (pills, tabs, buttons).
 */
@Composable
fun Modifier.liquidGlassCapsule(
    isDark: Boolean = true,
    tint: Color? = null
): Modifier {
    val resolvedTint = tint ?: LumaDesign.glassTint(isDark)
    val borderColor = if (isDark) LumaDesign.GlassBorderDark else LumaDesign.GlassBorderLight
    val shape = androidx.compose.foundation.shape.CapsuleShape
    return this
        .clip(shape)
        .background(resolvedTint, shape)
        .border(0.5.dp, borderColor, shape)
}

/**
 * Rounded rectangle liquid glass surface (cards, dialogs, sheets).
 */
@Composable
fun Modifier.liquidGlassCard(
    cornerRadius: Dp = LumaDesign.CornerLarge,
    isDark: Boolean = true,
    tint: Color? = null
): Modifier {
    val resolvedTint = tint ?: LumaDesign.glassTint(isDark)
    val borderColor = if (isDark) LumaDesign.GlassBorderDark else LumaDesign.GlassBorderLight
    val shape = RoundedCornerShape(cornerRadius)
    return this
        .clip(shape)
        .background(resolvedTint, shape)
        .border(0.5.dp, borderColor, shape)
}

/**
 * Cover art style matching Luma's lumaCoverStyle:
 * - Rounded corners (standard = 8dp)
 * - Shadow in light mode, thin border in dark mode
 */
@Composable
fun Modifier.lumaCoverStyle(
    cornerRadius: Dp = LumaDesign.CornerStandard,
    isDark: Boolean = true
): Modifier {
    val shape = RoundedCornerShape(cornerRadius)
    return this
        .clip(shape)
        .then(
            if (isDark) {
                Modifier.border(1.dp, LumaDesign.BorderDark, shape)
            } else {
                Modifier.shadow(2.dp, shape, clip = false)
            }
        )
}
