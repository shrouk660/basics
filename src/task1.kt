fun getMin(numbers: List<Int>): Int {
    var min = numbers[0]

    for (number in numbers) {
        if (number < min) {
            min = number
        }
    }

    return min
}

fun main() {
    val numbers = listOf(8, 0, 1, 5)

    val min = getMin(numbers)

    println("Minimum = $min")
}