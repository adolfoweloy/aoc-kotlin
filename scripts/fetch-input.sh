#!/usr/bin/env bash
# Downloads Advent of Code puzzle inputs into inputs/<year>/dayNN.txt
#
# Usage:
#   scripts/fetch-input.sh <day> [year]        e.g. scripts/fetch-input.sh 1
#   scripts/fetch-input.sh <from>-<to> [year]  e.g. scripts/fetch-input.sh 1-5 2023
#
# Year defaults to the current year.
#
# Needs your adventofcode.com session cookie (browser dev tools -> Cookies -> "session"),
# taken from $AOC_SESSION or from the file .aoc-session at the project root (gitignored).
# Files that already exist are skipped, so the AoC servers are only asked once per input.
set -euo pipefail

root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

usage() { sed -n '2,12p' "$0" | sed 's/^# \{0,1\}//'; exit 1; }

[[ $# -ge 1 && $# -le 2 ]] || usage
days="$1"
year="${2:-$(date +%Y)}"

if [[ "$days" =~ ^([0-9]+)-([0-9]+)$ ]]; then
  from=$((10#${BASH_REMATCH[1]})); to=$((10#${BASH_REMATCH[2]}))
elif [[ "$days" =~ ^[0-9]+$ ]]; then
  from=$((10#$days)); to=$from
else
  usage
fi
[[ "$year" =~ ^[0-9]{4}$ ]] || usage
(( from >= 1 && to <= 25 && from <= to )) || { echo "days must be within 1-25" >&2; exit 1; }

session="${AOC_SESSION:-}"
if [[ -z "$session" && -f "$root/.aoc-session" ]]; then
  session="$(tr -d '[:space:]' < "$root/.aoc-session")"
fi
if [[ -z "$session" ]]; then
  echo "No session cookie: set AOC_SESSION or put it in $root/.aoc-session" >&2
  exit 1
fi

# AoC asks automated tools to identify themselves; set AOC_USER_AGENT to add your contact info.
user_agent="${AOC_USER_AGENT:-aoc-kotlin fetch-input.sh (curl)}"

mkdir -p "$root/inputs/$year"
status=0
for ((day = from; day <= to; day++)); do
  target="$root/inputs/$year/$(printf 'day%02d' "$day").txt"
  if [[ -s "$target" ]]; then
    echo "skip   $year day $day (already at ${target#"$root"/})"
    continue
  fi

  tmp="$(mktemp)"
  code="$(curl -sS -o "$tmp" -w '%{http_code}' \
    -A "$user_agent" \
    -H "Cookie: session=$session" \
    "https://adventofcode.com/$year/day/$day/input")" || code="curl-error"

  if [[ "$code" == "200" ]]; then
    mv "$tmp" "$target"
    echo "saved  $year day $day -> ${target#"$root"/} ($(wc -l < "$target") lines)"
  else
    case "$code" in
      400|500) hint="session cookie missing or expired" ;;
      404)     hint="puzzle not unlocked yet" ;;
      *)       hint="$(head -c 200 "$tmp")" ;;
    esac
    echo "FAILED $year day $day: HTTP $code - $hint" >&2
    rm -f "$tmp"
    status=1
  fi
done
exit $status
