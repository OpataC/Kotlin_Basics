fun main() {

    // 1. PRINTING
    println("=== 1. Printing ===")
    println("Hello, Kotlin!")
    print("Learning ")
    println("the basics.")
    println("Hello, I am learning the kotlin basics.")

    // 2. VARIABLES (val vs var)
    println("\n=== 2. Variables ===")
    val birthYear = 1995      // 'val' is read-only (cannot be changed later)
    println("birthYear: $birthYear")

    var currentYear = 2026    // 'var' is mutable (can be reassigned)
    println("Current year: $currentYear")

    currentYear = 2027
    println("Next year: $currentYear")


    // 3. DATA TYPES
    println("\n=== 3. Data Types ===")
    val language: String = "Kotlin"
    val version: Int = 2
    val price: Double = 49.99
    val grade: Char = 'A'
    val isLearning: Boolean = true

    println("Language: $language, Version: $version, Price: $price, Grade: $grade, Active: $isLearning")

// 4. OPERATORS
    println("\n=== 4. Operators ===")
    val a = 15
    val b = 4

    // Arithmetic Operators
    println("Addition (a + b): ${a + b}")
    println("Subtraction (a - b): ${a - b}")
    println("Multiplication (a * b): ${a * b}")
    println("Division (a / b): ${a / b}")
    println("Modulus / Remainder (a % b): ${a % b}")

    // Comparison & Logical Operators
    val isGreater = a > b
    val bothTrue = (a > 10) && (b < 5)
    println("Is a > b? $isGreater")
    println("Are both conditions true? $bothTrue")


}