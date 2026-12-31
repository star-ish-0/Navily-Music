package com.navily.music.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.shapes.Capsule

/**
 * Liquid Glass effect modifier inspired by Luma Music / iOS 26 design.
 * Uses the AndroidLiquidGlass (backdrop) library for real-time blur, vibrancy and lens effects.
 */
@Composable
fun Modifier.liquidGlass(
    shape: Shape = CircleShape,
    blurRadius: Dp = 4.dp,
    lensRadius: Dp = 12.dp,
    vibrancyEnabled: Boolean = true
): Modifier {
    val backdrop = rememberLayerBackdrop()
    return this.drawBackdrop(
        backdrop = backdrop,
        shape = { shape },
        effects = {
            if (vibrancyEnabled) vibrancy()
            blur(blurRadius.value)
            lens(lensRadius.value, lensRadius.value * 2)
        }
    )
}

/**
 * Circular liquid glass button (44dp touch target, HIG-compliant).
 */
@Composable
fun Modifier.liquidGlassCircle(
    size: Dp = 44.dp,
    blurRadius: Dp = 4.dp
): Modifier {
    val backdrop = rememberLayerBackdrop()
    return this
        .size(size)
        .clip(CircleShape)
        .drawBackdrop(
            backdrop = backdrop,
            shape = { CircleShape },
            effects = {
                vibrancy()
                blur(blurRadius.value)
                lens(12f, 24f)
            }
        )
}

/**
 * Capsule-shaped liquid glass control (pills, tabs).
 */
@Composable
fun Modifier.liquidGlassCapsule(
    blurRadius: Dp = 4.dp
): Modifier {
    val backdrop = rememberLayerBackdrop()
    return this
        .clip(Capsule())
        .drawBackdrop(
            backdrop = backdrop,
            shape = { Capsule() },
            effects = {
                vibrancy()
                blur(blurRadius.value)
                lens(12f, 24f)
            }
        )
}

/**
 * Rounded rectangle liquid glass surface (cards, dialogs, sheets).
 */
@Composable
fun Modifier.liquidGlassCard(
    cornerRadius: Dp = 16.dp,
    blurRadius: Dp = 8.dp
): Modifier {
    val backdrop = rememberLayerBackdrop()
    val shape = RoundedCornerShape(cornerRadius)
    return this
        .clip(shape)
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                vibrancy()
                blur(blurRadius.value)
                lens(16f, 32f)
            }
        )
}
