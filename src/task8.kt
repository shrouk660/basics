fun getDistinctNumbers(numbers: List<Int>) {
    var count = 0
    var result = ""

    for (i in numbers.indices) {
        var num = false

        for (j in 0 until i) {
            if (numbers[i] == numbers[j]) {
                num = true
                break
            }
        }

        if (!num) {
            result += "${numbers[i]} "
            count++
        }
    }

    println("The number of distinct number : $count")
    println("The distinct number are : $result")
}

fun main() {
    getDistinctNumbers(listOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2))
}