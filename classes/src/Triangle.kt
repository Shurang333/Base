class Triangle(val A: Point, val B: Point, val C: Point) {

    fun isValid(): Boolean {
        val area = calculateArea()
        return area > 0.0001
    }

    fun calculateArea(): Double {
        return Math.abs((A.x * (B.y - C.y) + B.x * (C.y - A.y) + C.x * (A.y - B.y)) / 2.0)
    }

    fun containsPoint(P: Point): Boolean {
        val areaABC = calculateArea()
        val areaPBC = Triangle(P, B, C).calculateArea()
        val areaPCA = Triangle(A, P, C).calculateArea()
        val areaPAB = Triangle(A, B, P).calculateArea()

        val total = areaPBC + areaPCA + areaPAB
        return Math.abs(areaABC - total) < 0.0001
    }
}