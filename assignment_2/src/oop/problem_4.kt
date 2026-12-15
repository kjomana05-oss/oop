package oop

abstract class Shape(var color: String) {
    abstract fun getArea(): Double

    override fun toString(): String {
        return "Shape(color=$color)"
    }
}

class ShapeRectangle(color: String, var length: Int, var width: Int) : Shape(color) {
    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle(color=$color, length=$length, width=$width)"
    }
}

class ShapeTriangle(color: String, var base: Int, var height: Int) : Shape(color) {
    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle(color=$color, base=$base, height=$height)"
    }
}

fun main() {
    val shapes: List<Shape> = listOf(
        ShapeRectangle("Red", 5, 4),
        ShapeTriangle("Green", 6, 3)
    )

    for (shape in shapes) {
        println(shape.toString())
        println("Area = ${shape.getArea()}")
        println("---")
    }
}