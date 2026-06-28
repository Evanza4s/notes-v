package com.example.todo_firebease.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.todo_firebease.R
import com.example.todo_firebease.models.DataModel
import com.example.todo_firebease.models.Priority
import com.example.todo_firebease.viewmodels.TodoViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTodoScreen(
    navController: NavController,
    todoId: String?,
    todoViewModel: TodoViewModel = viewModel()
) {
    val context = LocalContext.current
    val todos by todoViewModel.todos.collectAsState()
    
    val existingTodo = remember(todoId, todos) {
        todos.find { it.id == todoId }
    }

    var title by remember { mutableStateOf(existingTodo?.title ?: "") }
    var description by remember { mutableStateOf(existingTodo?.description ?: "") }
    var priority by remember { mutableStateOf(existingTodo?.priority ?: Priority.MEDIUM) }
    var dueDateMillis by remember { mutableStateOf(existingTodo?.dueDateMillis ?: (System.currentTimeMillis() + 86400000)) }

    var showPriorityDropdown by remember { mutableStateOf(false) }

    val dateFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
    val calendar = Calendar.getInstance().apply { timeInMillis = dueDateMillis }

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Color(0xFF2563EB),
        unfocusedBorderColor = Color.DarkGray,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        cursorColor = Color(0xFF2563EB),
        focusedLabelColor = Color(0xFF2563EB),
        unfocusedLabelColor = Color.Gray,
        focusedContainerColor = Color.Black.copy(alpha = 0.5f), 
        unfocusedContainerColor = Color.Black.copy(alpha = 0.3f)
    )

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
                    title = { Text(if (existingTodo == null) "Tambah Tugas" else "Edit Tugas", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Judul") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = textFieldColors,
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Deskripsi") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    colors = textFieldColors,
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedButton(
                    onClick = { 
                        com.example.todo_firebease.ui.components.ShowTimePicker(context) { selectedTime ->
                            dueDateMillis = selectedTime
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White,
                        containerColor = Color.Black.copy(alpha = 0.3f)
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.DarkGray),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tenggat Waktu: ${dateFormat.format(Date(dueDateMillis))}")
                }

                ExposedDropdownMenuBox(
                    expanded = showPriorityDropdown,
                    onExpandedChange = { showPriorityDropdown = it }
                ) {
                    OutlinedTextField(
                        value = priority.name,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Prioritas") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showPriorityDropdown) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        colors = textFieldColors,
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = showPriorityDropdown,
                        onDismissRequest = { showPriorityDropdown = false },
                        modifier = Modifier.background(Color(0xFF1F2937))
                    ) {
                        Priority.values().forEach { prio ->
                            DropdownMenuItem(
                                text = { Text(prio.name, color = Color.White) },
                                onClick = {
                                    priority = prio
                                    showPriorityDropdown = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        if (title.isBlank()) {
                            Toast.makeText(context, "Judul tidak boleh kosong", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        
                        val todo = DataModel(
                            id = existingTodo?.id ?: "",
                            title = title,
                            description = description,
                            dueDateMillis = dueDateMillis,
                            priority = priority,
                            isDone = existingTodo?.isDone ?: false
                        )

                        if (existingTodo == null) {
                            todoViewModel.addTodo(todo)
                        } else {
                            todoViewModel.updateTodo(todo)
                        }
                        
                        navController.popBackStack()
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2563EB),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Simpan Tugas", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
