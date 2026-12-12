fun containsValue(numbers: List<Int>, num: Int) {
    val isFound = numbers.contains(num)
    println(if (isFound) "Yes" else "No")
}

fun main() {
    containsValue(listOf(8, 0, 1, 5), 1)
}