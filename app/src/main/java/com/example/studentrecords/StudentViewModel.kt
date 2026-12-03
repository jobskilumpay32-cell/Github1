package com.example.studentrecords

import androidx.lifecycle.ViewModel
import com.example.studentrecords.data.Student
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class StudentViewModel : ViewModel() {
    private val _students = MutableStateFlow<List<Student>>(
        listOf(
            Student(id = 1, name = "Alice Smith", course = "Computer Science", yearLevel = 3),
            Student(id = 2, name = "Bob Jones", course = "Information Technology", yearLevel = 2)
        )
    )
    val students: StateFlow<List<Student>> = _students.asStateFlow()

    suspend fun getStudent(id: Int): Student? {
        return _students.value.find { it.id == id }
    }

    fun insertStudent(student: Student) {
        val newId = (_students.value.maxOfOrNull { it.id } ?: 0) + 1
        _students.value = _students.value + student.copy(id = newId)
    }

    fun updateStudent(student: Student) {
        _students.value = _students.value.map {
            if (it.id == student.id) student else it
        }
    }

    fun deleteStudent(student: Student) {
        _students.value = _students.value.filter { it.id != student.id }
    }
}
