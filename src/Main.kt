fun main() {
    println("Введите строку:")
    val text = readLine() ?: ""


    val result = mutableMapOf<Char, Int>()


    for (char in text) {
        if (result.containsKey(char)) {

            result[char] = result[char]!! + 1
        } else {

            result[char] = 1
        }
    }


    val sortedKeys = result.keys.sorted()


    println("\nРезультат:")
    for (char in sortedKeys) {
        println("$char - ${result[char]}")
    }
}