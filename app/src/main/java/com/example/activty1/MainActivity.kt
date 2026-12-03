package com.example.activty1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.activty1.ui.theme.Activty1Theme
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.ui.AddStudentScreen
import com.example.studentrecords.ui.EditStudentScreen
import com.example.studentrecords.ui.StudentListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Activty1Theme {
                val studentViewModel = remember { StudentViewModel() }
                var currentScreen by remember { mutableStateOf<Screen>(Screen.List) }
                var selectedStudentId by remember { mutableStateOf<Int?>(null) }

                when (val screen = currentScreen) {
                    is Screen.List -> {
                        StudentListScreen(
                            viewModel = studentViewModel,
                            onAddStudent = { currentScreen = Screen.Add },
                            onEditStudent = { id ->
                                selectedStudentId = id
                                currentScreen = Screen.Edit(id)
                            }
                        )
                    }
                    is Screen.Add -> {
                        AddStudentScreen(
                            viewModel = studentViewModel,
                            onDone = { currentScreen = Screen.List }
                        )
                    }
                    is Screen.Edit -> {
                        EditStudentScreen(
                            viewModel = studentViewModel,
                            studentId = screen.id,
                            onDone = { currentScreen = Screen.List }
                        )
                    }
                }
            }
        }
    }
}

sealed class Screen {
    object List : Screen()
    object Add : Screen()
    data class Edit(val id: Int) : Screen()
}
