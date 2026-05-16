package com.example.halli_santhe.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object ProductDetails : Screen("details/{productId}") {
        fun createRoute(productId: String) = "details/$productId"
    }
    object AddProduct : Screen("add_product")
}