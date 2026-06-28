package com.example.todo_firebease.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.todo_firebease.R
import com.example.todo_firebease.models.DataModel
import com.example.todo_firebease.models.Priority
import com.example.todo_firebease.viewmodels.AuthViewModel
import com.example.todo_firebease.viewmodels.TodoViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

import com.example.todo_firebease.ui.components.TodoPostCard
import com.example.todo_firebease.ui.components.CustomSearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    todoViewModel: TodoViewModel = viewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val todos by todoViewModel.todos.collectAsState()
    val isLoading by todoViewModel.isLoading.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    val filteredTodos = remember(todos, searchQuery) {
        if (searchQuery.isBlank()) todos else todos.filter { it.title.contains(searchQuery, ignoreCase = true) }
    }

    val context = androidx.compose.ui.platform.LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.RequestPermission(),
        onResult = { /* Do nothing, just ask */ }
    )

    LaunchedEffect(Unit) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
        authViewModel.fetchCurrentUser()
        todoViewModel.loadTodos()
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Image(
            painter = painterResource(R.drawable.logo_vanzart1),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth(0.8f)
                .scale(1.8f)
                .offset(x = (-93).dp, y = 50.dp)
                .alpha(0.2f)
        )

        Image(
            painter = painterResource(R.drawable.logo_vanzart1),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .fillMaxWidth(0.8f)
                .scale(1.8f)
                .offset(x = 93.dp, y = (-50).dp)
                .alpha(0.2f)
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { 
                        Column {
                            Text("Halo, ${currentUser?.firstName ?: "User"}!", fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Mari selesaikan tugas Anda hari ini", style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        actionIconContentColor = Color.White
                    ),
                    actions = {
                        TextButton(onClick = {
                            authViewModel.logout()
                            navController.navigate("login") {
                                popUpTo("home") { inclusive = true }
                            }
                        }) {
                            Text("Logout", color = Color(0xFF2563EB))
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate("add_edit_todo") },
                    containerColor = Color(0xFF2563EB),
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Task")
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                if (isLoading && todos.isEmpty()) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = Color(0xFF2563EB)
                    )
                } else {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)
                    ) {
                        CustomSearchBar(
                            query = searchQuery,
                            onQueryChange = { searchQuery = it },
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )
                        
                        if (filteredTodos.isEmpty()) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Text(
                                    text = if (searchQuery.isNotEmpty()) "Tugas tidak ditemukan" else "Belum ada tugas. Tekan + untuk menambah!",
                                    modifier = Modifier.align(Alignment.Center),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.LightGray
                                )
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(bottom = 16.dp, top = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(filteredTodos, key = { it.id }) { todo ->
                                    TodoPostCard(
                                        task = todo,
                                        onCheckedChange = { todoViewModel.toggleTodoStatus(todo) },
                                        onDelete = { todoViewModel.deleteTodo(todo) },
                                        onClick = { navController.navigate("task_detail/${todo.id}") }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
