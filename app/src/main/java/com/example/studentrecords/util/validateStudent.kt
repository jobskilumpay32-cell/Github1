package com.example.studentrecords.util

fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) return "Name cannot be empty"
    if (course.isBlank()) return "Course cannot be empty"
    val year = yearText.toIntOrNull()
    if (year == null || year <= 0) return "Year level must be a valid positive number"
    return null
}
