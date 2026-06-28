package com.example.note_firebase.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.note_firebase.ui.screens.AddEditNoteScreen
import com.example.note_firebase.ui.screens.HomeScreen
import com.example.note_firebase.ui.screens.LoginScreen
import com.example.note_firebase.ui.screens.RegisterScreen
import com.example.note_firebase.ui.screens.SplashScreen
import com.example.note_firebase.ui.screens.NoteDetailScreen
import com.example.note_firebase.viewmodels.AuthViewModel
import com.example.note_firebase.viewmodels.NoteViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val noteViewModel: NoteViewModel = viewModel()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onSplashFinished = {
                val currentUser = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser
                if (currentUser != null) {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                } else {
                    navController.navigate("login") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            })
        }
        composable("login") {
            LoginScreen(navController = navController, authViewModel = authViewModel)
        }
        composable("register") {
            RegisterScreen(navController = navController, authViewModel = authViewModel)
        }
        composable("home") {
            HomeScreen(navController = navController, authViewModel = authViewModel, noteViewModel = noteViewModel)
        }
        composable("add_edit_note") {
            AddEditNoteScreen(navController = navController, noteViewModel = noteViewModel)
        }
        composable(
            route = "add_edit_note/{noteId}",
            arguments = listOf(navArgument("noteId") { type = NavType.StringType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId")
            AddEditNoteScreen(
                navController = navController,
                noteId = noteId,
                noteViewModel = noteViewModel
            )
        }
        composable(
            route = "note_detail/{noteId}",
            arguments = listOf(navArgument("noteId") { type = NavType.StringType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId") ?: ""
            NoteDetailScreen(
                navController = navController,
                noteId = noteId,
                noteViewModel = noteViewModel
            )
        }
    }
}
