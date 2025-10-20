class Point(val x: Double, val y: Double) {
    fun distanceTo(other: Point): Double {
        return Math.sqrt((x - other.x) * (x - other.x) + (y - other.y) * (y - other.y))
    }

    override fun toString(): String {
        return "($x, $y)"
    }
}