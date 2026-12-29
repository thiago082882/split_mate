package com.splitmate.presentation.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalBar
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.ui.theme.CatBarBg
import com.splitmate.ui.theme.CatBarFg
import com.splitmate.ui.theme.CatEducationBg
import com.splitmate.ui.theme.CatEducationFg
import com.splitmate.ui.theme.CatFoodBg
import com.splitmate.ui.theme.CatFoodFg
import com.splitmate.ui.theme.CatGiftBg
import com.splitmate.ui.theme.CatGiftFg
import com.splitmate.ui.theme.CatHealthBg
import com.splitmate.ui.theme.CatHealthFg
import com.splitmate.ui.theme.CatHomeBg
import com.splitmate.ui.theme.CatHomeFg
import com.splitmate.ui.theme.CatLeisureBg
import com.splitmate.ui.theme.CatLeisureFg
import com.splitmate.ui.theme.CatShoppingBg
import com.splitmate.ui.theme.CatShoppingFg
import com.splitmate.ui.theme.CatTransportBg
import com.splitmate.ui.theme.CatTransportFg
import com.splitmate.ui.theme.CatTravelBg
import com.splitmate.ui.theme.CatTravelFg

val ExpenseCategory.icon: ImageVector
    get() = when (this) {
        ExpenseCategory.FOOD -> Icons.Rounded.Restaurant
        ExpenseCategory.BAR -> Icons.Rounded.LocalBar
        ExpenseCategory.TRANSPORT -> Icons.Rounded.DirectionsCar
        ExpenseCategory.TRAVEL -> Icons.Rounded.Flight
        ExpenseCategory.SHOPPING -> Icons.Rounded.ShoppingBag
        ExpenseCategory.HOME -> Icons.Rounded.Home
        ExpenseCategory.HEALTH -> Icons.Rounded.LocalHospital
        ExpenseCategory.EDUCATION -> Icons.AutoMirrored.Rounded.MenuBook
        ExpenseCategory.LEISURE -> Icons.Rounded.Bolt
        ExpenseCategory.GIFT -> Icons.Rounded.CardGiftcard
    }

val ExpenseCategory.foreground: Color
    get() = when (this) {
        ExpenseCategory.FOOD -> CatFoodFg
        ExpenseCategory.BAR -> CatBarFg
        ExpenseCategory.TRANSPORT -> CatTransportFg
        ExpenseCategory.TRAVEL -> CatTravelFg
        ExpenseCategory.SHOPPING -> CatShoppingFg
        ExpenseCategory.HOME -> CatHomeFg
        ExpenseCategory.HEALTH -> CatHealthFg
        ExpenseCategory.EDUCATION -> CatEducationFg
        ExpenseCategory.LEISURE -> CatLeisureFg
        ExpenseCategory.GIFT -> CatGiftFg
    }

val ExpenseCategory.background: Color
    get() = when (this) {
        ExpenseCategory.FOOD -> CatFoodBg
        ExpenseCategory.BAR -> CatBarBg
        ExpenseCategory.TRANSPORT -> CatTransportBg
        ExpenseCategory.TRAVEL -> CatTravelBg
        ExpenseCategory.SHOPPING -> CatShoppingBg
        ExpenseCategory.HOME -> CatHomeBg
        ExpenseCategory.HEALTH -> CatHealthBg
        ExpenseCategory.EDUCATION -> CatEducationBg
        ExpenseCategory.LEISURE -> CatLeisureBg
        ExpenseCategory.GIFT -> CatGiftBg
    }
