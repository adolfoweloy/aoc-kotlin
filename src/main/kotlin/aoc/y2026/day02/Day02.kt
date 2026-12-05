package aoc.y2026.day02

import aoc.common.*

const val WAYPOINTS = "roygbv"

fun main() {
    fun part1(input: List<String>): Int = distance(input[0]).second

    fun part2(input: List<String>): Int = distance(rearrange(input[0])).second

    // checking test inputs
    check(part1(listOf("obbvb")) == 16) { "part1 sample: got ${part1(listOf("obbvb"))}" }
    check(part2(listOf("rybryb")) == 32) { "part2 sample: got ${part2(listOf("rybryb"))}" }

    // print solutions
    val input = readInput(2026, 2)
    part1(input).println()
    part2(input).println()
}

fun step(waypoint: Char): Int = WAYPOINTS.indexOf(waypoint) + 1

fun steps(from: Char, to: Char): Int =
    (step(to) - step(from)).mod(WAYPOINTS.length)
        .let { if (it == 0) 6 else it }

fun previous(colour: Char): Char =
    WAYPOINTS[(WAYPOINTS.indexOf(colour) - 1).mod(WAYPOINTS.length)]

fun generateSorted(): String =
    generateSequence('r') { previous(it) }.take(WAYPOINTS.length).joinToString("")

fun distance(program: String): Pair<Char, Int> =
    program.fold('r' to 0) { (from, sum), next -> next to sum + steps(from, next) }

fun rearrange(program: String): String =
    generateSorted().map { colour -> colour.toString().repeat(program.count { it == colour }) }.joinToString("")
