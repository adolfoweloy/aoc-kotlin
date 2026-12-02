package aoc.common

import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readLines

/**
 * Reads lines from inputs/<year>/dayNN<suffix>.txt, e.g. readInput(2023, 5, "_test").
 */
fun readInput(year: Int, day: Int, suffix: String = "") =
    Path("inputs/$year/day%02d$suffix.txt".format(day)).readLines()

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
