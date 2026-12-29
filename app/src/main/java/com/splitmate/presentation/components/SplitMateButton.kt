package com.splitmate.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.ComponentSize
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.PrimaryStrong
import com.splitmate.ui.theme.PrimaryVariant
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextStyles

@Composable
fun SplitMateButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    isLoading: Boolean = false,
    enabled: Boolean = true
) {
    val gradient = if (enabled && !isLoading)
        Brush.horizontalGradient(listOf(PrimaryVariant, PrimaryStrong))
    else
        Brush.horizontalGradient(listOf(PrimaryVariant.copy(.4f), PrimaryStrong.copy(.4f)))

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(ComponentSize.buttonHeight)
            .clip(AppShape.button)
            .background(gradient)
            .clickable(enabled = enabled && !isLoading, onClick = onClick)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color       = Color.White,
                strokeWidth = 2.dp,
                modifier    = Modifier.size(22.dp)
            )
        } else {
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                if (leadingIcon != null) {
                    Icon(leadingIcon, null, tint = Color.White, modifier = Modifier.size(IconSize.sm))
                }
                Text(text, color = Color.White, style = TextStyles.labelLg, fontWeight = FontWeight.Bold)
            }
        }
    }
}
