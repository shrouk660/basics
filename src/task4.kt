fun calculateEven(numbers: List<Int>): Int {
    var sum = 0

    for (number in numbers) {
        if (number % 2 == 0) {
            sum += number
        }
    }

    return sum
}

fun main() {
    val num = calculateEven(listOf(1, 4, 2, 5, -1, 8))
    println(num)
}