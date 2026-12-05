abstract class Day<I, E>(val day: Int, val year: Int) {

    abstract fun parse(input: I? = null, extra: E? = null): Any

    abstract fun part1(input: I? = null, extra: E? = null): Any

    abstract fun part2(input: I? = null, extra: E? = null): Any
}