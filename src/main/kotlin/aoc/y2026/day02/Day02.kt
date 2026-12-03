package aoc.y2026.day02

import aoc.common.*

fun main() {
    fun part1(input: List<String>): Int = distance(input[0]).second

    fun part2(input: List<String>): Int = 0

    // checking test inputs
    val testInput = listOf("obbvb")
    check(part1(testInput) == 16) { "part1 sample: got ${part1(testInput)}" }
    check(part2(testInput) == 0) { "part2 sample: got ${part2(testInput)}" }

    // print solutions
    val input = readInput(2026, 2)
    part1(input).println()
    part2(input).println()
}

fun distance(program: String): Pair<Char, Int> =
    program.fold('r' to 0) { (from, sum), next -> next to sum + steps(from, next) }

fun steps(from: Char, to: Char) =
    (WAYPOINTS[to]!! - WAYPOINTS[from]!!).mod(WAYPOINTS.size)
        .let { if (it == 0) 6 else it }

val WAYPOINTS = mapOf(
    'r' to 1,
    'o' to 2,
    'y' to 3,
    'g' to 4,
    'b' to 5,
    'v' to 6,
)