
import java.awt.Color
import kotlin.math.sqrt
fun main() {
    val triangle = Triangle(
        color = "red",
        filled = true,
        side1 = 3.0,
        side2 = 4.0,
        side3 = 5.0
    )

    println("Triangle:")
    println(triangle.ToString())
    println("Area = ${triangle.getArea()}")
    println("Perimeter = ${triangle.getPerimeter()}")
    println("Color = ${triangle.color}")
    println("Filled = ${triangle.filled}")

    println("--------------------")

    val rectangle = Rectangle(
        height = 5.0,
        width = 4.0,
        color = "blue",
        filled = false
    )

    println("Rectangle:")
    println(rectangle.ToString())
    println("Area = ${rectangle.getArea()}")
    println("Perimeter = ${rectangle.getPerimeter()}")
    println("Color = ${rectangle.color}")
    println("Filled = ${rectangle.filled}")
}
abstract class GeometricObject(var color: String = "white", var filled: Boolean = false) {
    abstract fun ToString(): String
}

class Triangle(
    color: String, filled: Boolean,
    var side1: Double = 1.0,
    var side2: Double = 1.0,
    var side3: Double = 1.0
) : GeometricObject(color = color, filled = filled) {
    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    fun getArea() : Double{
        var halfPerimeter: Double = getPerimeter() / 2
        return sqrt(
            halfPerimeter *
                    (halfPerimeter - side1) *
                    (halfPerimeter - side2) *
                    (halfPerimeter - side3)
        )
    }

    override fun ToString(): String {
        return "Triangle: side1 = $side1, side2 = $side2,side3 = $side3"
    }
}

class Rectangle(
    var height: Double = 1.0, var width: Double = 1.0,
    color: String, filled: Boolean
) :
    GeometricObject(color, filled) {
    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun ToString(): String {
        return "Rectangle: height = $height, width =$width"
    }
}
