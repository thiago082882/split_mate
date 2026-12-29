package com.splitmate.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes

val SplitMateShapes = Shapes(
    extraSmall = RoundedCornerShape(Radius.xs),
    small      = RoundedCornerShape(Radius.sm),
    medium     = RoundedCornerShape(Radius.md),
    large      = RoundedCornerShape(Radius.lg),
    extraLarge = RoundedCornerShape(Radius.xl)
)

object AppShape {
    val chip      = RoundedCornerShape(Radius.sm)
    val card      = RoundedCornerShape(Radius.lg)
    val cardLarge = RoundedCornerShape(Radius.xl)
    val sheet     = RoundedCornerShape(topStart = Radius.xxl, topEnd = Radius.xxl)
    val button    = RoundedCornerShape(Radius.lg)
    val input     = RoundedCornerShape(Radius.md)
    val badge     = RoundedCornerShape(Radius.sm)
    val icon      = RoundedCornerShape(Radius.md)
    val circle    = RoundedCornerShape(Radius.full)
}
