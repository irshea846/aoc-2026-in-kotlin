import java.io.File

class Day01 : Day<Nothing, Nothing>(1, 2022) {

    val ids = File("src/input/Day01.txt").readLines().map { it.toInt() } //readInput("Day01")
    lateinit var sortedIds: List<Int>
    override fun parse(input: Nothing?, extra: Nothing?) {
        sortedIds = ids.groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key }
    }

    override fun part1(input: Nothing?, extra: Nothing?): Any {
        return sortedIds.take(3)
            .reduce(Math::multiplyExact)
    }

    override fun part2(input: Nothing?, extra: Nothing?): Any {
        return sortedIds.takeLast(3)
            .reduce(Math::multiplyExact)
    }

}



fun main() {

    val day01 = Day01()
    day01.parse()

    // Test if implementation meets criteria from the description, like:
    // check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
     val testInput = readInput("Day01")
    check(day01.part1() == 165807936)
    check(day01.part2() == 302342992)

}
