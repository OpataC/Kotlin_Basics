class Student(
    val studentId: String,
    val name: String,
    var age: Int,
    val course: String,
    var marks: Double
) {
    fun evaluatePerformance(): String {
        return if (marks >= 80.0) {
            "Grade: A (Distinction) | Status: PASS"
        } else if (marks >= 70.0) {
            "Grade: B (Credit) | Status: PASS"
        } else if (marks >= 60.0) {
            "Grade: C (Merit) | Status: PASS"
        } else if (marks >= 50.0) {
            "Grade: D (Pass) | Status: PASS"
        } else {
            "Grade: F (Fail) | Status: RETAKE"
        }
    }

    fun displayStudentInfo() {
        println("ID: $studentId | Name: $name | Age: $age | Course: $course")
        println("Marks: $marks% | ${evaluatePerformance()}")
        println("--------------------------------------------------")
    }
}

fun main() {
    println("=== STUDENT MANAGEMENT PROJECT ===\n")

    val students = listOf(
        Student("STD001", "Collins", 31, "Software Development", 86.5),
        Student("STD002", "Mary", 21, "Data Analytics", 72.0),
        Student("STD003", "John", 23, "Web Development", 45.5)
    )

    students.forEach { it.displayStudentInfo() }

    val average = students.map { it.marks }.average()
    val topStudent = students.maxByOrNull { it.marks }

    println("Class Average Marks: ${"%.2f".format(average)}%")
    if (topStudent != null) {
        println("Top Performing Student: ${topStudent.name} (${topStudent.marks}%)")
    }
}
