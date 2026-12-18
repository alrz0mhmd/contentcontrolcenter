package com.contentcontrolcenter.core.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.contentcontrolcenter.core.ui.theme.GlassBorderDark
import com.contentcontrolcenter.core.ui.theme.GlassBorderLight
import com.contentcontrolcenter.core.ui.theme.GlassSurfaceDark
import com.contentcontrolcenter.core.ui.theme.GlassSurfaceLight

@Composable
fun LiquidGlassChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isDark: Boolean = isSystemInDarkTheme()
) {
    val glassSurface = if (isDark) GlassSurfaceDark else GlassSurfaceLight
    val glassBorder = if (isDark) GlassBorderDark else GlassBorderLight

    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = glassSurface,
            selectedContainerColor = glassSurface.copy(alpha = 0.9f)
        ),
        border = BorderStroke(1.dp, glassBorder)
    )
}
