import kotlin.io.path.Path
import kotlin.io.path.readLines

class Day05 : Day<List<String>, Nothing>(5, 2026) {

    override fun parse(input: List<String>?, extra: Nothing?): List<String> {
        return input!!.first().trim().split("\\s+".toRegex()).map { it.removeSurrounding("[", "]") }
    }

    override fun part1(input: List<String>?, extra: Nothing?): Long {
        val buttons = input!!
        val reachable = mutableSetOf(0L)
        var currentLayer = setOf(0L)
        repeat(3) {
            val nextLayer = mutableSetOf<Long>()
            for (num in currentLayer) {
                for (button in buttons) {
                    val newNum = press(button, num)
                    nextLayer.add(newNum)
                    reachable.add(newNum)
                }
            }
            currentLayer = nextLayer
        }
        return reachable.sum()
    }

    override fun part2(input: List<String>?, extra: Nothing?): Long {
        val buttons = input!!
        val reachable = mutableSetOf(0L)
        var currentLayer = setOf(0L)
        while (currentLayer.isNotEmpty()) {
            val nextLayer = mutableSetOf<Long>()
            for (num in currentLayer) {
                for (button in buttons) {
                    val newNum = press(button, num)
                    if (newNum <= 9999L && reachable.add(newNum)) {
                        nextLayer.add(newNum)
                    }
                }
            }
            currentLayer = nextLayer
        }
        return reachable.sum()
    }

    fun press(token: String, current: Long): Long {
        return when {
            token == "oct" -> current.toString(8).toLong()
            token == "bksp" -> current / 10
            token.startsWith("*") -> current * token.drop(1).toLong()
            token.startsWith("/") -> current / token.drop(1).toLong()
            "->" in token -> {
                val (from, to) = token.split("->")
                current.toString().replace(from, to).toLong()
            }
            else -> {
                val newStr = "$current$token"
                if (current == 0L) token.toLong() else if (newStr.length > 4) current else newStr.toLong()
            }
        }
    }

}

fun main() {


    val day05 = Day05()

    val input = Path("src/input/Day05_Test.txt").readLines()
    val tokens = day05.parse(input)
    check(day05.part1(tokens) == 4268L)
    check(day05.part2(tokens) == 35332647L)


    val input1 = Path("src/input/Day05.txt").readLines()
    val tokens1 = day05.parse(input1)
    check(day05.part1(tokens1) == 25131L)
    check(day05.part2(tokens1) == 40235559L)
}
