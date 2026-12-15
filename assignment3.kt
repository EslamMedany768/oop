package oop

open class Person(var name: String, var address: String) {
    override fun toString(): String {
        return "${name}($address)"
    }

}

class Student(
    var numCourses: Int = 0,
    private val courses: MutableList<String> = mutableListOf<String>(),
    private val grades: MutableList<Int> = mutableListOf<Int>(),
    name: String,
    address: String
) : Person(name, address) {
    override fun toString(): String {
        return "Student: $name($address)"
    }

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses = courses.size
    }

    fun printGrade() {
        println("courses ${courses}")
        println("grades ${grades}")
    }

    fun getAverageGrades(): Double {
        var sum = 0.0
        for (i in grades) {
            sum += i
        }
        return sum / grades.size
    }
}

class Teacher(
    private var numCourses: Int = 0,
    val courses: MutableList<String> = mutableListOf(),
    name: String,
    address: String
) : Person(name, address) {
    override fun toString(): String {
        return "Teacher: $name($address)"
    }

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        } else {
            courses.add(course)
            numCourses += 1
            return true
        }

    }

    fun removeCourse(course: String): Boolean {
        if (courses.contains(course)) {
            courses.remove(course)
            numCourses -= 1
            return true
        }else{
            return false
        }

    }

}


