package com.splitmate.navigation

sealed class Screen(val route: String) {

    data object Splash         : Screen("splash")
    data object Onboarding     : Screen("onboarding")
    data object Home           : Screen("home")
    data object Scanner        : Screen("scanner")
    data object History        : Screen("history")
    data object Notifications  : Screen("notifications")

    data object Detail : Screen("detail/{expenseId}") {
        fun createRoute(expenseId: Long) = "detail/$expenseId"
        const val ARG_EXPENSE_ID = "expenseId"
        fun deepLinkUri(expenseId: Long)  = "splitmate://detail/$expenseId"
        const val DEEP_LINK_PATTERN       = "splitmate://detail/{expenseId}"
    }

    companion object {
        const val NOTIFICATIONS_DEEP_LINK = "splitmate://notifications"
    }
}
