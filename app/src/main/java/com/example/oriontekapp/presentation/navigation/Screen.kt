package com.example.oriontekapp.presentation.navigation

sealed class Screen(val route: String) {
    object ClientList : Screen("client_list")

    object ClientDetail : Screen("client_detail/{clientId}") {
        const val ROUTE = "client_detail/{clientId}"
        fun createRoute(clientId: Long) = "client_detail/$clientId"
    }

    object ClientForm : Screen("client_form/{clientId}") {
        const val ROUTE = "client_form/{clientId}"
        fun createRoute(clientId: Long = -1L) = "client_form/$clientId"
    }
}
