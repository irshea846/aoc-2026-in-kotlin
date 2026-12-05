class Day04 : Day<List<String>?, Nothing?>(4, 2026) {

    override fun parse(input: List<String>?, extra: Nothing?): Any {
        TODO("Not yet implemented")
    }

    override fun part1(input: List<String>?, extra: Nothing?): Int {
        val lines = input!!
        var result = 0
        for (line in lines) {
            for (k in 1.. line.length) {
                val pattern = CharArray(k) { '?' }
                var valid = true
                for (i in line.indices) {
                    if (line[i] == '?') continue
                    val slot = i % k
                    if (pattern[slot] == '?') {
                        pattern[slot] = line[i]
                    } else if (pattern[slot] != line[i]) {
                        valid = false
                        break
                    }
                }
                if (valid) {
                    result += k
                    break
                }
            }
        }
        println("****Part 1 result: $result")
        return result
    }

    override fun part2(input: List<String>?, extra: Nothing?): Int {
        val lines = input!!
        val strBuilder = StringBuilder()
        for (line in lines) {
            strBuilder.append(line)
        }
        val str = strBuilder.toString()
        var result = 0
        for (k in 1.. str.length) {
            val pattern = CharArray(k) { '?' }
            var valid = true
            for (i in str.indices) {
                if (str[i] == '?') continue
                val slot = i % k
                if (pattern[slot] == '?') {
                    pattern[slot] = str[i]
                } else if (pattern[slot] != str[i]) {
                    valid = false
                    break
                }
            }
            if (valid) {
                result += k
                break
            }
        }
        println("****Part 2 result: $result")
        return result
    }
}

fun main() {
    val day04 = Day04()

    val test = listOf("rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???")
    check(day04.part1(test) == 16)

    val input = readInput("input/Day04")
    check(day04.part1(input) == 8076)
    check(day04.part2(input) == 1520)

}