# aoc-kotlin

My [Advent of Code][aoc] solutions in [Kotlin][kotlin], organised by year and day.
The project started from JetBrains' [Advent of Code Kotlin Template][template].

## Layout

```
src/main/kotlin/aoc/
├── common/Utils.kt        shared helpers (readInput, println, ...)
├── y2023/
│   ├── day01/Day01.kt     package aoc.y2023.day01
│   └── ...
└── y2026/
    └── day01/Day01.kt     package aoc.y2026.day01
inputs/                    puzzle inputs, NOT committed (see below)
└── 2026/
    ├── day01.txt
    └── day01.sample.txt
```

Each day has its own package, so top-level helpers in one day never clash with
another day or year. Kotlin package names can't start with a digit, which is why
years are written `y2023`, `y2026`, ...

## Running a day

Each `DayNN.kt` has its own `main()`. It checks `part1`/`part2` against the
puzzle's example and then prints the answers for the real input. Run it with the
gutter icon next to `main` in IntelliJ IDEA (the working directory must be the
project root, which is the default).

## Inputs

Files live in `inputs/<year>/` and are read with `readInput`:

| Call                           | File                           |
|--------------------------------|--------------------------------|
| `readInput(2026, 1)`           | `inputs/2026/day01.txt`        |
| `readInput(2026, 1, "sample")` | `inputs/2026/day01.sample.txt` |

Use `"sample2"` etc. when a part has a different example.

### Why inputs are not committed

The whole `inputs/` folder is gitignored on purpose. The creator of Advent of
Code [asks people not to redistribute][aoc-about] the puzzle text or puzzle
inputs, including in public repositories. Every player gets their own input, and
published inputs make it easy to copy answers or to reconstruct the puzzles.
The example files (`*.sample.txt`) are copied from the puzzle text, so they
stay out of the repository too.

It also isn't needed: your input for a puzzle never changes, so it can always be
downloaded again.

### Getting inputs

Download them by hand while logged in to adventofcode.com:

- Real input: open `https://adventofcode.com/<year>/day/<day>/input` and save it
  as `inputs/<year>/dayNN.txt`.
- Example: copy it from the puzzle text into `inputs/<year>/dayNN.sample.txt`.

## Starting a new day

1. Save the real input and the example as described in [Getting inputs](#getting-inputs).
2. Copy an existing day folder to `src/main/kotlin/aoc/y<year>/dayNN/`, then
   update the `package` line and the year and day in both `readInput` calls.
3. Put the example's expected answers in the `check(...)` lines and solve.

[aoc]: https://adventofcode.com
[aoc-about]: https://adventofcode.com/about
[kotlin]: https://kotlinlang.org
[template]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template
