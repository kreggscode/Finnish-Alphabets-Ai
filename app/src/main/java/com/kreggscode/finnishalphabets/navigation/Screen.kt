package com.kreggscode.finnishalphabets.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Alphabets : Screen("alphabets")
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
    object Culture : Screen("culture")
}
