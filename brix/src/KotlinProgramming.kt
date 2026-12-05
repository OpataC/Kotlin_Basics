// FUNCTION USING 'if' AND 'else'
fun evaluateStudentMarks(marks: Double): String {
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

// FUNCTION WITH LOOPS & COLLECTIONS
fun calculateAverage(scores: List<Double>): Double {
    var total = 0.0
    for (score in scores) {
        total += score
    }
    return total / scores.size
}

// MAIN FUNCTION FOR BASIC PRACTICE
fun main() {
    println("=== BASIC PROGRAMMING WITH KOTLIN ===\n")

    val sampleMarks = listOf(86.5, 72.0, 45.5)

    for (mark in sampleMarks) {
        val evaluation = evaluateStudentMarks(mark)
        println("Marks: $mark% -> $evaluation")
    }

    val average = calculateAverage(sampleMarks)
    println("\nAverage Score: ${"%.2f".format(average)}%")
}
