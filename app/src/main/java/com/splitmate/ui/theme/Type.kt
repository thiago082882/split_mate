package com.splitmate.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object AppFont {
    val Default = FontFamily.Default
}

object TextStyles {
    val amountLarge = TextStyle(
        fontFamily    = AppFont.Default,
        fontWeight    = FontWeight.ExtraBold,
        fontSize      = 40.sp,
        lineHeight    = 48.sp,
        letterSpacing = (-0.5).sp,
        color         = TextHigh
    )
    val amountMedium = TextStyle(
        fontFamily    = AppFont.Default,
        fontWeight    = FontWeight.Bold,
        fontSize      = 32.sp,
        lineHeight    = 38.sp,
        letterSpacing = (-0.25).sp,
        color         = TextHigh
    )
    val headingXl = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Black,
        fontSize   = 30.sp,
        lineHeight = 36.sp,
        color      = TextHigh
    )
    val headingLg = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.ExtraBold,
        fontSize   = 24.sp,
        lineHeight = 32.sp,
        color      = TextHigh
    )
    val headingMd = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Bold,
        fontSize   = 20.sp,
        lineHeight = 28.sp,
        color      = TextHigh
    )
    val headingSm = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Bold,
        fontSize   = 18.sp,
        lineHeight = 26.sp,
        color      = TextHigh
    )
    val bodyLg = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Normal,
        fontSize   = 16.sp,
        lineHeight = 24.sp,
        color      = TextHigh
    )
    val bodyMd = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Normal,
        fontSize   = 14.sp,
        lineHeight = 20.sp,
        color      = TextMedium
    )
    val bodySm = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Normal,
        fontSize   = 13.sp,
        lineHeight = 18.sp,
        color      = TextMedium
    )
    val labelLg = TextStyle(
        fontFamily    = AppFont.Default,
        fontWeight    = FontWeight.SemiBold,
        fontSize      = 14.sp,
        lineHeight    = 20.sp,
        letterSpacing = 0.1.sp,
        color         = TextHigh
    )
    val labelMd = TextStyle(
        fontFamily = AppFont.Default,
        fontWeight = FontWeight.Medium,
        fontSize   = 12.sp,
        lineHeight = 16.sp,
        color      = TextHigh
    )
    val overline = TextStyle(
        fontFamily    = AppFont.Default,
        fontWeight    = FontWeight.SemiBold,
        fontSize      = 11.sp,
        lineHeight    = 14.sp,
        letterSpacing = 1.5.sp,
        color         = TextMedium
    )
}

val SplitMateTypography = Typography(
    displayLarge   = TextStyles.amountLarge,
    displayMedium  = TextStyles.amountMedium,
    headlineLarge  = TextStyles.headingLg,
    headlineMedium = TextStyles.headingMd,
    titleLarge     = TextStyles.headingSm,
    titleMedium    = TextStyles.labelLg,
    bodyLarge      = TextStyles.bodyLg,
    bodyMedium     = TextStyles.bodyMd,
    bodySmall      = TextStyles.bodySm,
    labelLarge     = TextStyles.labelLg,
    labelMedium    = TextStyles.labelMd,
    labelSmall     = TextStyles.overline
)
