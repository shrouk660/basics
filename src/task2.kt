fun getSecondSmallest(numbers: List<Int>): Int {
    var min = Int.MAX_VALUE
    var secondSmallest = Int.MAX_VALUE

    for (number in numbers) {
        if (number < min) {
            secondSmallest = min
            min = number
        } else if (number < secondSmallest && number > min) {
            secondSmallest = number
        }
    }

    return secondSmallest
}