package com.splitmate.presentation.components

import com.splitmate.presentation.util.label
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.presentation.util.background
import com.splitmate.presentation.util.foreground
import com.splitmate.presentation.util.icon
import com.splitmate.ui.theme.AppShape

@Composable
fun CategoryIconBadge(
    category: ExpenseCategory,
    modifier: Modifier = Modifier,
    sizeDp: Int = 48
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(sizeDp.dp)
            .clip(AppShape.icon)
            .background(category.background)
    ) {
        Icon(
            imageVector        = category.icon,
            contentDescription = category.label,
            tint               = category.foreground,
            modifier           = Modifier.size((sizeDp * 0.52).dp)
        )
    }
}
