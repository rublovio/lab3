#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

rm -f logs/system-out.txt
mvn -q clean package

OUTPUT="$(mktemp)"
trap 'rm -f "$OUTPUT"' EXIT

java -jar target/lpnu-lab-3-variant10-1.0.0.jar <<'INPUT' | tee "$OUTPUT" >/dev/null
0.5
1.0
INPUT

assert_contains() {
  local needle="$1"
  if ! grep -Fq "$needle" "$OUTPUT"; then
    echo "TEST FAILED: output does not contain: $needle" >&2
    exit 1
  fi
}

assert_count() {
  local expected="$1"
  local pattern="$2"
  local actual
  actual="$(grep -Ec "$pattern" "$OUTPUT")"
  if [[ "$actual" != "$expected" ]]; then
    echo "TEST FAILED: expected $expected matches for pattern '$pattern', got $actual" >&2
    exit 1
  fi
}

assert_contains "Лабораторна робота 3"
assert_contains "Варіант 10"
assert_contains "1. Виведення фрази 50 разів через for та while"
assert_contains "2. Виведення годин і хвилин через цикл for"
assert_contains "3. Виведення годин і хвилин через цикл while"
assert_contains "4. Виведення годин, хвилин і секунд"
assert_contains "5. Табулювання функції для варіанту 10"
assert_contains "f(x) = sqrt(x^3 + x + 1.5) / (x + 1)"
assert_contains "2 h 59 min"
assert_contains "2 h 59 min 59 sec"
assert_contains "x =  0.0; f(x) =  1.224745; поза діапазоном"
assert_contains "x =  1.0; f(x) =  0.935414; у діапазоні"
assert_count 50 '^for [0-9]{2}:'
assert_count 50 '^while [0-9]{2}:'
assert_count 2 '^Кількість значень у діапазоні: 5$'

if [[ ! -s logs/system-out.txt ]]; then
  echo "TEST FAILED: logs/system-out.txt was not created or is empty" >&2
  exit 1
fi

if ! grep -Fq "Лабораторна робота 3" logs/system-out.txt; then
  echo "TEST FAILED: log file does not contain program output" >&2
  exit 1
fi

echo "All tests passed."
