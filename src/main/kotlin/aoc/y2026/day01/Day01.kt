package aoc.y2026.day01

import aoc.common.*

fun main() {
    fun part1(input: List<String>): Int = 0

    fun part2(input: List<String>): Int = 0

    // checking test inputs
    val testInput = readInput(2026, 1, "sample")
    check(part1(testInput) == 0)
    check(part2(testInput) == 0)

    // print solutions
    val input = readInput(2026, 1)
    part1(input).println()
    part2(input).println()
}
