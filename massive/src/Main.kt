//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Выберите задачу (1-5):")
    when (readln()) {
        "1" -> task1()
        "2" -> task2()
        "3" -> task3()
        "4" -> task4()
        "5" -> task5()
        else -> println("Неверный выбор")
    }
}

fun task1(){
    println("Кол-во строк:")
    val stroks = readln().toInt()
    println("Кол-во столбцов:")
    val stonks = readln().toInt()
    var count = stonks * stonks
    var i = 0
    var arr1: Array<Int> = Array(count) { 0 }
    while (count > i) {
        println("Введите " + count + " трехзначных чисел:")
        arr1[i] = readln().toInt()
        i++
    }
    for (i in 0 until stroks) {
        for (j in 0 until stonks) {
            print("${arr1[i]}\t")
        }
        println()
    }
    val nums = mutableSetOf<Char>()

    for (i in 0 until stroks) {
        for (j in 0 until stonks) {
            val num = arr1[i].toString()
            for (digit in num) {
                nums.add(digit)
            }
        }
    }

    println("Разных цифр использовано: ${nums.size}")
}
fun task2(){
    var c = 0
    val arr1 = arrayOf(
        intArrayOf(5, 9, 6, 7, 2),
        intArrayOf(9, 8, 4, 5, 3),
        intArrayOf(6, 4, 3, 8, 7),
        intArrayOf(7, 5, 8, 4, 8),
        intArrayOf(2, 3, 7, 8, 1)
    )
    for (i in 0 until 5) {
        for (j in i+1 until 5){
           if (arr1[i][j] != arr1[j][i])
           {
              c--
               break
           }
            else {
               c++
               break
            }
        }
    }
    if (c < 4) {
        println("Не семетричен")
    }
    else {
        println("Семетричен")
    }
}
fun task3(){
    val letters = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЬЫЪЭЮЯ"
    val nums = intArrayOf(21,13,4,20,22,1,25,12,24,14,2,28,9,23,3,29,6,16,15,11,26,5,30,27,8,18,10,33,31,32,19,7,17)

    // Создаем словари для перевода
    val letterToNum = mutableMapOf<Char, Int>()
    val numToLetter = mutableMapOf<Int, Char>()

    for (i in letters.indices) {
        letterToNum[letters[i]] = nums[i]
        numToLetter[nums[i]] = letters[i]
    }

    // Данные из примера
    val key = "ПОЛЕ"
    val text = "СООБЩЕНИЕ"

    // Шифруем
    var result = ""
    for (i in text.indices) {
        val textChar = text[i]
        val keyChar = key[i % key.length]

        val textNum = letterToNum[textChar]!!
        val keyNum = letterToNum[keyChar]!!

        val newNum = (textNum + keyNum - 2) % 33 + 1
        result += numToLetter[newNum]!!
    }

    println("Исходный: $text")
    println("Зашифрованный: $result")
}
fun task4(){

}
fun task5(){
    println("Введите слова через пробел:")
    val input = readLine()!!
    val words = input.split(" ").toTypedArray()

    val groups = groupWords(words)

    println("\nГруппы слов:")
    groups.forEach { group ->
        println(group.joinToString(", "))
    }
}

fun groupWords(words: Array<String>): List<List<String>> {
    val groups = mutableMapOf<String, MutableList<String>>()

    for (word in words) {
        val sortedLetters = word.toCharArray().sorted().joinToString("")

        if (groups.containsKey(sortedLetters)) {
            groups[sortedLetters]!!.add(word)
        } else {
            groups[sortedLetters] = mutableListOf(word)
        }
    }

    return groups.values.toList()
}
