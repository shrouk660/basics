fun countGeneral(numbers: List<Int>) {
    for (i in numbers.indices) {
        var isDuplicate = false

        for (j in 0 until i) {
            if (numbers[i] == numbers[j]) {
                isDuplicate = true
                break
            }
        }

        if (!isDuplicate) {
            var count = 0
            for (number in numbers) {
                if (number == numbers[i]) {
                    count++
                }
            }
            println("${numbers[i]} -> $count")
        }
    }
}

fun main() {
    countGeneral(listOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2))
}