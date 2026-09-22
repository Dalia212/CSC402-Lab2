package edu.iau.cshj.csc402.csc402lab2


//  Task 1: Variables, types and string templates
fun task1() {
    val university = "Imam Abdulrahman Bin Faisal University"
    val courseCode = "CSC 402"
    var creditHours = 3
    var studentsEnrolled = 28
    val isElective = false

    println("$courseCode has $studentsEnrolled students enrolled ($creditHours credit hours).")

    // Add two more students
    studentsEnrolled += 2
    println("$courseCode has $studentsEnrolled students enrolled ($creditHours credit hours).")

    // Print length of university
    println("University name length: ${university.length}")


}

// Task 2: Functions, default values and named arguments
fun greetStudent(name: String, course: String = "CSC 402"): String {
    return "Welcome to $course, $name!"
}

fun finalMark(quizzes: Double, project: Double, finalExam: Double): Double =
    (quizzes * 0.10) + (project * 0.70) + (finalExam * 0.20)

fun printBanner(title: String, width: Int = 40) {
    val line = "-".repeat(width)
    println(line)
    println(title)
    println(line)
}

fun task2() {
    printBanner("CSC 402 Lab 2")

    // Call greetStudent without course (uses default)
    println(greetStudent("Sara"))
    // Call greetStudent with different course
    println(greetStudent("Ali", "CSC 403"))

    // Call finalMark with positional arguments
    println("Mark 1: ${finalMark(80.0, 90.0, 85.0)}")
    // Call finalMark with named arguments (different order)
    println("Mark 2: ${finalMark(finalExam = 85.0, quizzes = 80.0, project = 90.0)}")
}

//  Task 3: Decisions with if and when
fun letterGrade(mark: Int): String = when {
    mark in 95..100 -> "A+"
    mark in 90..94 -> "A"
    mark in 85..89 -> "B+"
    mark in 80..84 -> "B"
    mark in 75..79 -> "C+"
    mark in 70..74 -> "C"
    mark in 65..69 -> "D+"
    mark in 60..64 -> "D"
    mark in 0..59 -> "F"
    else -> "Invalid"
}

fun status(mark: Int): String = if (mark >= 60) "Pass" else "Fail"

fun task3() {
    val marks = listOf(97, 88, 74, 61, 45, 130)
    for (mark in marks) {
        println("Mark $mark -> ${letterGrade(mark)} (${status(mark)})")
    }
}

//  Task 4: Null safety
fun describeTeam(teamName: String?): String {
    return teamName?.let { "Team: $it (${it.length} characters)" } ?: "Team not registered yet"
}

fun task4() {
    val nickname: String? = null
    val fullName: String = "Abdullah Al-Qahtani"

    println(fullName.length)
    println(nickname?.length) // Prints null safely


    println(nickname ?: "no nickname set")

    // describeTeam with value and null
    println(describeTeam("Team Falcon"))
    println(describeTeam(null))


}

//  Task 5: Data classes and collections
data class Course(val code: String, val title: String, val credits: Int, val days: String)

fun findCourse(list: List<Course>, code: String): String {
    return list.firstOrNull { it.code == code }?.title ?: "Course not found"
}

fun task5() {
    val courses = listOf(
        Course("CSC 402", "Mobile Application Programming", 3, "Mon / Wed"),
        Course("CSC 311", "Database Systems", 4, "Sun / Tue"),
        Course("CSC 340", "Operating Systems", 3, "Mon / Wed"),
        Course("MATH 202", "Discrete Mathematics", 3, "Sun / Thu"),
        Course("ENG 214", "Technical Writing", 2, "Tue")
    )

    // Print all courses
    courses.forEach { println("${it.code} - ${it.title} (${it.credits} credits)") }

    // Filter courses with 3+ credits
    println("\nCourses with 3+ credits:")
    courses.filter { it.credits >= 3 }.forEach { println(it.title) }

    // Map to codes
    println("\nCourse codes: ${courses.map { it.code }}")

    // Sum of credits
    println("Total credits: ${courses.sumOf { it.credits }}")

    // Find course
    println("\nFinding CSC 402: ${findCourse(courses, "CSC 402")}")
    println("Finding CSC 999: ${findCourse(courses, "CSC 999")}")

    // Copy with modification
    val modifiedCourse = courses[0].copy(credits = 4)
    println("\nOriginal: ${courses[0]}")
    println("Modified: $modifiedCourse")
}

fun main() {
    println(" Task 1 ")
    task1()
    println("\n Task 2 ")
    task2()
    println("\n Task 3 ")
    task3()
    println("\n Task 4 ")
    task4()
    println("\n Task 5 ")
    task5()
}