package com.splitmate.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun ErrorMessage(text: String, modifier: Modifier = Modifier) {
    Text(
        text      = text,
        style     = TextStyles.bodyMd,
        color     = TextMedium,
        textAlign = TextAlign.Center,
        modifier  = modifier
            .fillMaxWidth()
            .padding(Spacing.xxl)
    )
}
