fun assignGrades(studentScores: List<Int>) {
    var bestScore = studentScores[0]
    for (score in studentScores) {
        if (score > bestScore) {
            bestScore = score
        }
    }

    for (i in studentScores.indices) {
        val score = studentScores[i]
        val grade = if (score >= bestScore - 10) {
            "A"
        } else if (score >= bestScore - 20) {
            "B"
        } else if (score >= bestScore - 30) {
            "C"
        } else if (score >= bestScore - 40) {
            "D"
        } else {
            "F"
        }
        println("Student ${i + 1} score is $score and grade is $grade")
    }
}

fun main() {
    assignGrades(listOf(40, 55, 70, 58))
}