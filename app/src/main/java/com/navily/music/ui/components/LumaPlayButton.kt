package com.navily.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CapsuleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Play
import com.navily.music.ui.theme.LumaDesign

/**
 * The wide Play capsule in album and playlist headers.
 * Port of Luma PlayButton.swift — Capsule fill with accent color.
 */
@Composable
fun LumaPlayButton(
    label: String = "Play",
    isDisabled: Boolean = false,
    accentColor: Color = LumaDesign.Accent,
    labelColor: Color = LumaDesign.AccentTextDark,
    height: Dp? = null,
    onClick: () -> Unit
) {
    val capsuleFill = if (isDisabled) accentColor.copy(alpha = 0.45f) else accentColor

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (height != null) Modifier.height(height) else Modifier)
            .background(capsuleFill, CapsuleShape),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Lucide.Play,
            contentDescription = null,
            tint = labelColor,
            modifier = Modifier.padding(end = LumaDesign.SpacingS)
        )
        Text(
            text = label,
            color = labelColor,
            fontSize = LumaDesign.TextCellTitle,
            fontWeight = FontWeight.SemiBold
        )
    }
}
