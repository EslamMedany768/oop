package oop

import kotlin.math.sqrt

fun main() {
    var rectangle: Rectangle = Rectangle(length = 4, width = 2, color = "red")
    var triangle: Triangle = Triangle(base = 6, height = 2, color = "red")
    println(rectangle.toString())
    println(triangle.toString())
}


abstract class Shape(var color: String) {
    abstract fun getArea(): Double
    override fun toString(): String {
        return super.toString()
    }
}

class Rectangle(var length: Int, var width: Int, color: String) : Shape(color) {
    override fun getArea(): Double {
        return (width * length).toDouble()
    }

    override fun toString(): String {
        return "Rectangle Area=${getArea()}"
    }
}

class Triangle(var base: Int, var height: Int, color: String) : Shape(color) {

    override fun getArea(): Double {

        return 0.5 * base * (height)

    }

    override fun toString(): String {
        return "Triangle Area=${getArea()}"
    }
}