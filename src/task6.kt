fun calculateAverage(numbers: List<Int>): Double {
    var sum = 0
    for (number in numbers) {
        sum += number
    }
    return sum.toDouble() / numbers.size
}

fun analyzeScores(numbers: List<Int>) {
    val average = calculateAverage(numbers)
    var above = 0
    var below = 0
    var equal = 0
    for (number in numbers) {
        if (number > average) {
            above++
        } else if (number < average) {
            below++
        } else {
            equal++
        }
    }
    println("Above average : $above")
    println("Below average : $below")
    println("Equal average : $equal")
}

fun main() {
    analyzeScores(listOf(8, 5, 1, 3))
}