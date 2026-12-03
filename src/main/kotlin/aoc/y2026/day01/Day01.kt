package aoc.y2026.day01

import aoc.common.*
import kotlin.collections.fold

fun main() {
    fun part1(input: List<String>): Int = multiply(topByFrequency(input, true))

    fun part2(input: List<String>): Int = multiply(topByFrequency(input, false))

    // checking test inputs
    val testInput = readInput(2026, 1, "sample")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // print solutions
    val input = readInput(2026, 1)
    part1(input).println()
    part2(input).println()
}

fun multiply(ids: List<Int>): Int = ids.fold(1) { acc, id -> acc * id }

fun topByFrequency(ids: List<String>, mostFrequent: Boolean): List<Int> {
    val counts = ids.asSequence().map { it.toInt() }.groupingBy { it }.eachCount().entries
    val sorted = if (mostFrequent) counts.sortedByDescending { it.value } else counts.sortedBy { it.value }
    return sorted.take(3).map { it.key }
}
