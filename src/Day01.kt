fun main() {

    fun parse(input: List<String>): Map<String, Int> {
        val partsMap = mutableMapOf<String, Int>()
        for (part in input) {
            partsMap[part] = partsMap.getOrDefault(part, 0) + 1
        }
        return partsMap
    }

    fun part1(input: List<String>): Int {
        val top3Keys = parse(input).entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }

        var answer = 1
        for (key in top3Keys) {
            answer *= key.toInt()
        }
        return answer
    }

    fun part2(input: List<String>): Int {
        val least3Keys = parse(input).entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }

        var answer = 1
        for (key in least3Keys) {
            answer *= key.toInt()
        }
        return answer
    }

    // Test if implementation meets criteria from the description, like:
    // check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01")
    check(part1(testInput) == 165807936)
    check(part2(testInput) == 302342992)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
