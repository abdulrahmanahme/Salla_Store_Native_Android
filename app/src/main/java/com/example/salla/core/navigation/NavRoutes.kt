package com.example.salla.core.navigation

object NavRoutes {

    const val HOME = "home"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"

    const val DETAILS = "details/{productId}"

    fun details(productId: Int): String {
        return "details/$productId"
    }
}