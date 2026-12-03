package com.example.activty1.util

// Returns an error message, or null when all inputs are valid.
fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) {
        return "Name is required."
    }
    if (course.isBlank()) {
        return "Course is required."
    }
    val year = yearText.trim().toIntOrNull()
    if (year == null || year !in 1..5) {
        return "Year level must be a number from 1 to 5."
    }
    return null
}