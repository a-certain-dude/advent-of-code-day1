import java.io.File

fun main() {
    val numbers = File("src/day1/input.txt")
        .readLines()
        .map { num -> num.toInt() }
    for (first in numbers) {
        for (second in numbers) {
            for (third in numbers) {
                if (first + second + third == 2020) {
                    println("$first, $second, $third")
                    println(first * second * third)
                    return
                }
            }

        }
    }


}