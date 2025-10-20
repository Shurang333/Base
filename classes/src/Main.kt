fun main() {
    while (true) {
        println("\n=== ВЫБЕРИТЕ ЗАДАЧУ ===")
        println("1. Точка в треугольнике")
        println("2. Расстояние между точками")
        println("3. Min и max расстояния")
        println("0. Выход")

        when (readLine()) {
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "0" -> return
            else -> println("Не понял")
        }
    }
}
fun task1() {
    println("=== Точка в треугольнике ===")
    val A = readPoint("A")
    val B = readPoint("B")
    val C = readPoint("C")

    val triangle = Triangle(A, B, C)
    if (!triangle.isValid()) {
        println("Это не треугольник!")
        return
    }

    val P = readPoint("P")

    if (triangle.containsPoint(P)) {
        println("Точка ВНУТРИ треугольника")
    } else {
        println("Точка СНАРУЖИ треугольника")
    }
}

fun task2() {
    println("=== Расстояние между точками ===")
    val A = readPoint("A")
    val B = readPoint("B")

    val distance = A.distanceTo(B)
    println("Расстояние: $distance")
}

fun task3() {
    println("=== Минимальное и максимальное расстояние ===")
    print("Сколько точек? ")
    val n = readLine()!!.toInt()

    if (n < 3) {
        println("Нужно минимум 3 точки!")
        return
    }

    val points = mutableListOf<Point>()
    for (i in 1..n) {
        points.add(readPoint("P$i"))
    }

    var minDist = Double.MAX_VALUE
    var maxDist = 0.0

    for (i in 0 until points.size) {
        for (j in i + 1 until points.size) {
            val dist = points[i].distanceTo(points[j])
            if (dist < minDist) minDist = dist
            if (dist > maxDist) maxDist = dist
        }
    }

    println("Минимальное расстояние: $minDist")
    println("Максимальное расстояние: $maxDist")
}

fun readDouble(prompt: String): Double {
    while (true) {
        print(prompt)
        try {
            return readLine()!!.toDouble()
        } catch (e: Exception) {
            println("Ошибка! Введите число.")
        }
    }
}

fun readPoint(name: String): Point {
    println("Точка $name:")
    val x = readDouble("X: ")
    val y = readDouble("Y: ")
    return Point(x, y)
}