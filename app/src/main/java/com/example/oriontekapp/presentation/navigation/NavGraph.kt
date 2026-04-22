package com.example.oriontekapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.oriontekapp.presentation.clientdetail.ClientDetailScreen
import com.example.oriontekapp.presentation.clientform.ClientFormScreen
import com.example.oriontekapp.presentation.clientlist.ClientListScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    var snackbarMessage by remember { mutableStateOf<String?>(null) }

    NavHost(
        navController = navController,
        startDestination = Screen.ClientList.route
    ) {
        composable(Screen.ClientList.route) {
            ClientListScreen(
                onNavigateToDetail = { clientId ->
                    navController.navigate(Screen.ClientDetail.createRoute(clientId))
                },
                onNavigateToForm = { clientId ->
                    navController.navigate(Screen.ClientForm.createRoute(clientId))
                },
                snackbarMessage = snackbarMessage,
                onSnackbarConsumed = { snackbarMessage = null }
            )
        }

        composable(
            route = Screen.ClientDetail.ROUTE,
            arguments = listOf(navArgument("clientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val clientId = backStackEntry.arguments?.getLong("clientId") ?: return@composable
            ClientDetailScreen(
                clientId = clientId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { id ->
                    navController.navigate(Screen.ClientForm.createRoute(id))
                },
                onClientDeleted = {
                    snackbarMessage = "Cliente eliminado"
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.ClientForm.ROUTE,
            arguments = listOf(navArgument("clientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val clientId = backStackEntry.arguments?.getLong("clientId") ?: -1L
            ClientFormScreen(
                clientId = clientId,
                onNavigateBack = { navController.popBackStack() },
                onSaved = { isEdit ->
                    snackbarMessage = if (isEdit) "Cliente actualizado" else "Cliente creado"
                    navController.popBackStack()
                }
            )
        }
    }
}
