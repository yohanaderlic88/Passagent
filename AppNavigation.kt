package com.secure.passagent.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.secure.passagent.ui.screens.dashboard.DashboardScreen
import com.secure.passagent.ui.screens.auth.PinScreen
import com.secure.passagent.ui.screens.password.PasswordDetailScreen
import com.secure.passagent.ui.screens.password.AddPasswordScreen
import com.secure.passagent.ui.screens.profile.ProfileScreen
import com.secure.passagent.ui.screens.backup.BackupScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "pin"
    ) {
        composable("pin") {
            PinScreen(
                onPinVerified = { 
                    navController.navigate("dashboard") {
                        popUpTo("pin") { inclusive = true }
                    }
                }
            )
        }
        
        composable("dashboard") {
            DashboardScreen(
                onAddPassword = { navController.navigate("add_password") },
                onPasswordClick = { passwordId ->
                    navController.navigate("password_detail/$passwordId")
                },
                onProfileClick = { navController.navigate("profile") },
                onBackupClick = { navController.navigate("backup") }
            )
        }
        
        composable("add_password") {
            AddPasswordScreen(
                onPasswordSaved = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
        
        composable("password_detail/{passwordId}") { backStackEntry ->
            val passwordId = backStackEntry.arguments?.getString("passwordId")?.toLongOrNull() ?: 0L
            PasswordDetailScreen(
                passwordId = passwordId,
                onBack = { navController.popBackStack() },
                onDelete = { navController.popBackStack() }
            )
        }
        
        composable("profile") {
            ProfileScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable("backup") {
            BackupScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}