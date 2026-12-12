fun selectionSort(numbers: MutableList<Int>) {
    for (i in numbers.indices) {
        var min = i
        for (j in i + 1 until numbers.size) {
            if (numbers[j] < numbers[min]) {
                min = j
            }
        }
        val temp = numbers[i]
        numbers[i] = numbers[min]
        numbers[min] = temp
    }
    println(numbers)
}

fun main() {
    selectionSort(mutableListOf(1, 0, 3, 6, 2, 5))
}