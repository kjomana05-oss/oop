package oop

open class Person(var name: String, var address: String) {
    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        print("$name's Grades: ")
        for (i in 0 until courses.size) {
            print("${courses[i]}: ${grades[i]}  ")
        }
        println()
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) return 0.0
        var sum = 0
        for (grade in grades) {
            sum += grade
        }
        return sum.toDouble() / grades.size
    }

    override fun toString(): String {
        return "Student: ${super.toString()}"
    }
}

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }

    override fun toString(): String {
        return "Teacher: ${super.toString()}"
    }
}

fun main() {
    val student = Student("Ali", "Cairo")
    println(student.toString())
    student.addCourseGrade("OOP", 90)
    student.addCourseGrade("Flutter", 95)
    student.printGrades()
    println("Average Grade: ${student.getAverageGrades()}")

    println("---")

    val teacher = Teacher("Mohamed", "Giza")
    println(teacher.toString())
    println("Add Kotlin: ${teacher.addCourse("Kotlin")}")
    println("Add Kotlin again: ${teacher.addCourse("Kotlin")}")
    println("Remove Dart: ${teacher.removeCourse("Dart")}")
    println("Remove Kotlin: ${teacher.removeCourse("Kotlin")}")
}