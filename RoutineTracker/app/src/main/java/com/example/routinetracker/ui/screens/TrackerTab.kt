package com.example.routinetracker.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material.icons.rounded.Work
import androidx.compose.ui.graphics.vector.ImageVector

enum class TrackerTab(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    TODAY("today", "Today", Icons.Rounded.Today),
    WORK("work", "Work", Icons.Rounded.Work),
    CALENDAR("calendar", "Calendar", Icons.Rounded.CalendarMonth),
    GROCERIES("groceries", "Groceries", Icons.Rounded.ShoppingCart),
    SELF_CARE("self_care", "Self-care", Icons.Rounded.Spa),
    FITNESS("fitness", "Fitness", Icons.Rounded.FitnessCenter),
    NOTEBOOK("notebook", "Notebook", Icons.Rounded.MenuBook),
    MONEY("money", "Money", Icons.Rounded.AccountBalanceWallet),
    RULES("rules", "Rules", Icons.Rounded.Rule)
}