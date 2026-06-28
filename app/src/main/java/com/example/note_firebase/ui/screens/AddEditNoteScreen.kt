package com.example.note_firebase.ui.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.note_firebase.R
import com.example.note_firebase.models.NoteModel
import com.example.note_firebase.viewmodels.NoteViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    navController: NavController,
    noteId: String? = null,
    noteViewModel: NoteViewModel = viewModel()
) {
    val notes by noteViewModel.notes.collectAsState()
    val noteToEdit = notes.find { it.id == noteId }

    var title by remember { mutableStateOf(noteToEdit?.title ?: "") }
    var description by remember { mutableStateOf(noteToEdit?.description ?: "") }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Color(0xFF2563EB),
        unfocusedBorderColor = Color.DarkGray,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedLabelColor = Color(0xFF3B82F6),
        unfocusedLabelColor = Color.Gray,
        cursorColor = Color(0xFF2563EB),
        errorBorderColor = Color.Red,
        errorTextColor = Color.Red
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
                    title = { Text(if (noteId == null) "Buat Catatan" else "Edit Catatan") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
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
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Judul Catatan") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = textFieldColors,
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Isi Catatan") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    colors = textFieldColors,
                    shape = RoundedCornerShape(12.dp),
                    maxLines = 15
                )

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        if (title.isBlank()) {
                            Toast.makeText(context, "Judul tidak boleh kosong", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        coroutineScope.launch {
                            if (noteId == null) {
                                val newNote = NoteModel(title = title, description = description)
                                noteViewModel.addNote(newNote)
                                Toast.makeText(context, "Catatan berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                            } else {
                                val updatedNote = noteToEdit!!.copy(
                                    title = title,
                                    description = description
                                )
                                noteViewModel.updateNote(updatedNote)
                                Toast.makeText(context, "Catatan diperbarui", Toast.LENGTH_SHORT).show()
                            }
                            navController.popBackStack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Simpan Catatan", color = Color.White, style = MaterialTheme.typography.titleMedium)
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
