import java.io.File

class Day02 : Day<String, CharArray>(2, 2026) {

    val pattern = charArrayOf('r', 'o', 'b', 'b', 'v', 'b')

    override fun parse(input: String?, extra: CharArray?): Any {
        TODO("Not yet implemented")
    }

    override fun part1(input: String?, extra: CharArray?): Int {
        val trackBase = input ?: "roygbv"
        val program = extra ?: pattern // e.g., [r, o, b, b, v, b]

        // 1. Create the infinite track: "roygbvroygbv..."
        val infiniteTrack = sequence {
            while (true) {
                yieldAll(trackBase.asIterable())
            }
        }
        val trackIter = infiniteTrack.iterator()

        var i = 0
        var steps = 0
        println("Start*******")
        for (j in program.indices) {
            while (true) {
                val currPoint = trackIter.next()
                if (currPoint == program[j] && i < j) {
                    steps += (j - i)
                    println("($i $j) $steps")
                    i = j
                    break
                }
            }
        }

        return steps
    }

    override fun part2(input: String?, extra: CharArray?): Int {
        TODO("Not yet implemented")
    }
}

fun main() {
    val day02 = Day02()

    val test_pattern_1 = charArrayOf('r', 'o', 'b', 'b', 'v', 'b') //robbvb
    val test_pattern_2 = charArrayOf('r', 'o', 'y', 'g', 'b', 'v') //roygbv
    val test_pattern_3 = charArrayOf('v', 'b', 'g', 'y', 'o', 'r') //vbgyor
    val test_pattern_4 = charArrayOf('v', 'v', 'v', 'v', 'v', 'v') //vvvvvv

    val test_data = "roygbv"

//    day02.part1(test_data, test_pattern_1).also(::println)
//    day02.part1(test_data, test_pattern_2).also(::println)
//    day02.part1(test_data, test_pattern_3).also(::println)
//    day02.part1(test_data, test_pattern_4).also(::println)
//    day02.parse()

//    val track = "roygbv"
//    val program = File("src/input/Day02.txt").readText().trim().toCharArray()
//
//    day02.part1(track, program).also(::println)
}