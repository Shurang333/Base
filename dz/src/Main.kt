//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Выберите задачу (1-6):")
    when (readln()) {
        "1" -> task1()
        "2" -> task2()
        "3" -> task3()
        "4" -> task4()
        "5" -> task5()
        "6" -> task6()
        else -> println("Неверный выбор")
    }
}

fun task1() {
    println("Введите строку:")
    val input = readln()
    val result = compressString(input)
    println("Результат: $result")
}

fun task2() {
    println("Введите строку:")
    val input = readln()
    val charCount = mutableMapOf<Char, Int>()

    for (char in input) {
        charCount[char] = charCount.getOrDefault(char, 0) + 1
    }

    println("Результат:")
    charCount.toSortedMap().forEach { (char, count) -> println("$char - $count") }
}

fun task3() {
    println("Введите натуральное число:")
    val number = readln().toInt()
    var n = number
    var binary = ""

    if (n == 0) binary = "0"
    while (n > 0) {
        binary = (n % 2).toString() + binary
        n /= 2
    }

    println("Двоичное представление: $binary")
}

fun task4() {
    println("Введите выражение (число1 число2 операция):")
    val parts = readln().split(" ")
    val num1 = parts[0].toDouble()
    val num2 = parts[1].toDouble()
    val operation = parts[2]

    val result = when (operation) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> num1 / num2
        else -> 0.0
    }

    println("Результат: $result")
}

fun task5() {
    println("Введите число n и основание x (через пробел):")
    val (nStr, xStr) = readln().split(" ")
    val n = nStr.toInt()
    val x = xStr.toInt()
    var y = 0
    var power = 1

    while (power < n) {
        power *= x
        y++
    }

    if (power == n) {
        println("Показатель степени: $y")
    } else {
        println("Целочисленный показатель не существует")
    }
}

fun task6() {
    println("Введите первую цифру:")
    val digit1 = readln()[0]
    println("Введите вторую цифру:")
    val digit2 = readln()[0]

    val num1 = "$digit1$digit2".toInt()
    val num2 = "$digit2$digit1".toInt()

    if (num1 % 2 != 0) {
        println(num1)
    } else if (num2 % 2 != 0) {
        println(num2)
    } else {
        println("Создать нечетное число невозможно")
    }
}

fun compressString(input: String): String {
    val resultBuilder = StringBuilder()
    var currentChar = input[0]
    var counter = 1
    for (i in 1 until input.length) {
        val currentSymbol = input[i]
        if (currentSymbol == currentChar) {
            counter++
        } else {
            resultBuilder.append(currentChar)
            if (counter > 1) {
                resultBuilder.append(counter)
            }
            currentChar = currentSymbol
            counter = 1
        }
    }
    resultBuilder.append(currentChar)
    if (counter > 1) {
        resultBuilder.append(counter)
    }
    return resultBuilder.toString()
}

