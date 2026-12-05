import java.io.File

class Day03 : Day<Array<CharArray>, Nothing>(3, 2022) {


    override fun parse(input: Array<CharArray>?, extra: Nothing?): Any {
        TODO("Not yet implemented")
    }

    override fun part1(input: Array<CharArray>?, extra: Nothing?): Int {
        var squares = 0
        val grid = input!!
        val m = input.size
        val n = input[0].size
        for (i in 0 until m - 1) {
            for (j in 0 until n - 1) {
                if (input[i][j] != '#') continue
                val maxD = minOf(m - 1 - i, n - 1 - j)
                for (d in 1 .. maxD) {
                    if (grid[i + d][j] == '#' && grid[i][j + d] == '#' && grid[i + d][j + d] == '#') {
                        squares++
                    }
                }
            }
        }

        println("****squares: $squares")
        return squares
    }

    override fun part2(input: Array<CharArray>?, extra: Nothing?): Int {
        var squares = 0
        val grid = input!!
        val m = input.size
        val n = input[0].size
        for (r in 0 until m - 1) {
            for (c in 0 until n - 1) {
                if (input[r][c] != '#') continue
                for (dr in 0 .. minOf(c, m - 1 - r)) {
                    for (dc in 1 .. minOf(m - 1 - r - dr, n - 1 - c)) {
                        if (grid[r + dr][c + dc] == '#' && grid[r + dr + dc][c + dc - dr] == '#' && grid[r + dc][c - dr] == '#') {
                            squares++
                        }
                    }
                }
            }
        }
        println("****squares: $squares")
        return squares
    }
}

fun main() {

    val day03 = Day03()

    val test = Array(7) { CharArray(7) { '#' } }
    check(day03.part1(test) == 91)
    check(day03.part2(test) == 196)

    val input = File("src/input/Day03.txt").readLines()
    val matrix: Array<CharArray> = input.map { it.toCharArray() }.toTypedArray()

    check(day03.part1(matrix) == 306)
    check(day03.part2(matrix) == 1254)
}