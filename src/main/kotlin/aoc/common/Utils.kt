package aoc.common

import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readLines

/**
 * Reads lines from inputs/<year>/dayNN[.<variant>].txt
 *
 *   readInput(2026, 1)            -> inputs/2026/day01.txt
 *   readInput(2026, 1, "sample")  -> inputs/2026/day01.sample.txt
 *   readInput(2026, 1, "sample2") -> inputs/2026/day01.sample2.txt
 */
fun readInput(year: Int, day: Int, variant: String? = null): List<String> {
    val name = "day%02d".format(day) + (variant?.let { ".$it" } ?: "")
    return Path("inputs/$year/$name.txt").readLines()
}

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)
