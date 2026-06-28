package com.example.todo_firebease.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todo_firebease.ui.screens.SplashScreen
import com.example.todo_firebease.ui.screens.HomeScreen
import com.example.todo_firebease.ui.screens.LoginScreen
import com.example.todo_firebease.ui.screens.RegisterScreen
import com.example.todo_firebease.ui.screens.AddEditTodoScreen
import com.example.todo_firebease.ui.screens.TaskDetailScreen
import com.example.todo_firebease.viewmodels.AuthViewModel
import com.example.todo_firebease.viewmodels.TodoViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val todoViewModel: TodoViewModel = viewModel()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onSplashFinished = {
                val currentUser = FirebaseAuth.getInstance().currentUser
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
            HomeScreen(navController = navController, authViewModel = authViewModel, todoViewModel = todoViewModel)
        }
        composable(
            route = "add_edit_todo?todoId={todoId}",
            arguments = listOf(navArgument("todoId") {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId")
            AddEditTodoScreen(navController = navController, todoId = todoId, todoViewModel = todoViewModel)
        }
        composable(
            route = "task_detail/{todoId}",
            arguments = listOf(navArgument("todoId") {
                type = NavType.StringType
            })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId") ?: ""
            TaskDetailScreen(navController = navController, todoId = todoId, todoViewModel = todoViewModel)
        }
    }
}
