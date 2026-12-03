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
scripts/fetch-input.sh     downloads puzzle inputs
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

### Downloading inputs

`scripts/fetch-input.sh` downloads real inputs into `inputs/<year>/dayNN.txt`:

```bash
scripts/fetch-input.sh 2           # day 2 of the current year
scripts/fetch-input.sh 1-5 2023    # days 1 to 5 of 2023
```

It needs your adventofcode.com `session` cookie. Copy it from your browser's dev
tools (Application/Storage → Cookies → `adventofcode.com`) into a `.aoc-session`
file at the project root (gitignored), or export it as `AOC_SESSION`. The cookie
lasts about a month; the script tells you when it has expired.

Files that already exist are skipped, so each input is requested only once.
Example inputs are part of the puzzle text and have to be copied by hand into
`dayNN.sample.txt`.

## Starting a new day

1. `scripts/fetch-input.sh <day>`
2. Copy the puzzle's example into `inputs/<year>/dayNN.sample.txt`.
3. Copy an existing day folder to `src/main/kotlin/aoc/y<year>/dayNN/`, then
   update the `package` line and the year and day in both `readInput` calls.
4. Put the example's expected answers in the `check(...)` lines and solve.

[aoc]: https://adventofcode.com
[aoc-about]: https://adventofcode.com/about
[kotlin]: https://kotlinlang.org
[template]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template
