# System Designs — Package 15: Collections, Parsing & Date Utilities (`programs/collectionsutils/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module closes the suite with **10 applied problem solvers and standard-library utilities**: logarithmic dual-array partitioning, order-preserving hashing, stateful RFC 4180 CSV & UTF-8 URL parsers, finite numeric validation, Bidirectional Roman conversion, `java.time` calendar math, and Java Streams analytics.

```mermaid
flowchart LR
    CU["collectionsutils Package"] --> ArrayHash["Arrays & Hashing: 141. MedianOfTwoSortedArrays / 142. GroupAnagrams / 143. SubarraySumEqualsK / 144. LongestConsecutiveSeq"]
    CU --> Parsers["Parsers & Formats: 145. ValidNumberParser / 146. RomanNumeralConverter / 148. CsvLineParser / 149. UrlQueryParser"]
    CU --> TimeStreams["Dates & Streams: 147. DateIntervalCalculator (LocalDate) / 150. StreamStatistics (Collectors)"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 141 | [`MedianOfTwoSortedArrays`](#141-medianoftwosortedarrays) | Shorter-array binary partition | `O(log min(m, n))` | `O(log(m/n))` / `O(1)` | [`MedianOfTwoSortedArrays.java`](../../programs/collectionsutils/MedianOfTwoSortedArrays.java) |
| 142 | [`GroupAnagrams`](#142-groupanagrams) | Sorted char key + `LinkedHashMap` | `O(n * L log L)` | `O(n * L)` | [`GroupAnagrams.java`](../../programs/collectionsutils/GroupAnagrams.java) |
| 143 | [`SubarraySumEqualsK`](#143-subarraysumequalsk) | Running prefix-sum count map | `O(n)` | `O(n)` | [`SubarraySumEqualsK.java`](../../programs/collectionsutils/SubarraySumEqualsK.java) |
| 144 | [`LongestConsecutiveSeq`](#144-longestconsecutiveseq) | `HashSet` sequence-start filter | `O(n)` expected | `O(n)` | [`LongestConsecutiveSeq.java`](../../programs/collectionsutils/LongestConsecutiveSeq.java) |
| 145 | [`ValidNumberParser`](#145-validnumberparser) | Linear character state flags | `O(n)` | `O(n)` trim copy | [`ValidNumberParser.java`](../../programs/collectionsutils/ValidNumberParser.java) |
| 146 | [`RomanNumeralConverter`](#146-romannumeralconverter) | Greedy subtractive table + lookahead | `O(L)` (`O(1)` bounded) | `O(1)` | [`RomanNumeralConverter.java`](../../programs/collectionsutils/RomanNumeralConverter.java) |
| 147 | [`DateIntervalCalculator`](#147-dateintervalcalculator) | `LocalDate` & `Period` APIs | `O(days)` / `O(1)` | `O(1)` | [`DateIntervalCalculator.java`](../../programs/collectionsutils/DateIntervalCalculator.java) |
| 148 | [`CsvLineParser`](#148-csvlineparser) | Quote-aware RFC 4180 FSM | `O(n)` | `O(n)` | [`CsvLineParser.java`](../../programs/collectionsutils/CsvLineParser.java) |
| 149 | [`UrlQueryParser`](#149-urlqueryparser) | Multi-value `LinkedHashMap` + UTF-8 | `O(n)` | `O(n)` | [`UrlQueryParser.java`](../../programs/collectionsutils/UrlQueryParser.java) |
| 150 | [`StreamStatistics`](#150-streamstatistics) | `groupingBy` + `summarizingDouble` | `O(n log n)` top / `O(n)` group | `O(n)` | [`StreamStatistics.java`](../../programs/collectionsutils/StreamStatistics.java) |

---

### 141. MedianOfTwoSortedArrays

- **Source**: [`MedianOfTwoSortedArrays.java`](../../programs/collectionsutils/MedianOfTwoSortedArrays.java)
- **Architecture & Responsibility**: Computes the exact combined median of two sorted integer arrays in logarithmic time.
- **API Contract**:
  - `public static double findMedian(int[] a, int[] b)`
- **Algorithm & Design Trade-offs**: Recursively ensures binary search runs over the shorter array (`first.length <= second.length`), probing cut `i` and derived `j = (m + n + 1)/2 - i` with `-inf/+inf` sentinel boundary guards until `leftA <= rightB && leftB <= rightA`, beating `O(m + n)` merge cleanly.
- **Complexity**: `O(log(min(m, n)))` time, `O(1)` working variables.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if both inputs are null/empty or unsorted (unreachable partition); gracefully coerces single null array to empty `int[0]`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()` (`{1,2}`, `{3,4}` -> `2.5`).

### 142. GroupAnagrams

- **Source**: [`GroupAnagrams.java`](../../programs/collectionsutils/GroupAnagrams.java)
- **Architecture & Responsibility**: Clusters case-folded anagram strings while preserving deterministic encounter order of groups and items.
- **API Contract**:
  - `public static List<List<String>> group(String[] words)`
- **Algorithm & Design Trade-offs**: Normalizes lowercase via `Locale.ROOT`, sorts characters into canonical string keys inside `LinkedHashMap<String, List<String>>`, returning `new ArrayList<>(groups.values())`.
- **Complexity**: `O(n * L log L)` time (`L` = average word length), `O(n * L)` group storage.
- **Invariants & Failure Guards**: Null/empty input yields `List.of()`; skips `null` word entries safely.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()`.

### 143. SubarraySumEqualsK

- **Source**: [`SubarraySumEqualsK.java`](../../programs/collectionsutils/SubarraySumEqualsK.java)
- **Architecture & Responsibility**: Counts all contiguous subarrays summing to target `k` (handling negatives & zeroes where sliding window fails).
- **API Contract**:
  - `public static int countSubarrays(int[] nums, int k)`
- **Algorithm & Design Trade-offs**: Seeds `prefixCounts.put(0, 1)` and queries `runningSum - k` frequency prior to updating `prefixCounts.merge(runningSum, 1, Integer::sum)`, solving negatives cleanly in `O(n)` instead of `O(n^2)` prefix scans.
- **Complexity**: `O(n)` expected time, `O(n)` prefix map space.
- **Invariants & Failure Guards**: Null or empty `nums` returns `0`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()` (`{1, 1, 1}, k=2` -> `2`).

### 144. LongestConsecutiveSeq

- **Source**: [`LongestConsecutiveSeq.java`](../../programs/collectionsutils/LongestConsecutiveSeq.java)
- **Architecture & Responsibility**: Finds the longest consecutive value run `x, x+1, ...` in an unsorted integer array in linear expected time.
- **API Contract**:
  - `public static int longestStreak(int[] nums)`
- **Algorithm & Design Trade-offs**: Deduplicates into `HashSet<Integer>` and strictly initiates upward `while (set.contains(cur + 1))` expansion **only** at sequence bottoms (`!set.contains(n - 1)`), ensuring each element touches at most two hash lookups overall instead of `O(n log n)` sorting.
- **Complexity**: `O(n)` expected time, `O(n)` hash-set space.
- **Invariants & Failure Guards**: Null/empty arrays return `0`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()` (`{100,4,200,1,3,2}` -> `4`).

### 145. ValidNumberParser

- **Source**: [`ValidNumberParser.java`](../../programs/collectionsutils/ValidNumberParser.java)
- **Architecture & Responsibility**: Validates decimal and scientific-notation string syntax (`-123.45e+6`) in a single linear scan without regex compilation or exception-driven parsing.
- **API Contract**:
  - `public static boolean isNumber(String input)`
- **Algorithm & Design Trade-offs**: Tracks three boolean flags (`seenDigit`, `seenDot`, `seenExp`). Rejects dots after dots or exponents, restricts `+/-` strictly to index `0` or right after `e`/`E`, and resets `seenDigit = false` on encountering `e`/`E` so exponent mantissa digits remain mandatory at return time (`return seenDigit`).
- **Complexity**: `O(n)` time, `O(n)` `trim()` copy.
- **Invariants & Failure Guards**: Rejects `null`, blank strings, `"1e"`, multiple dots/exponents cleanly returning `false`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()`.

### 146. RomanNumeralConverter

- **Source**: [`RomanNumeralConverter.java`](../../programs/collectionsutils/RomanNumeralConverter.java)
- **Architecture & Responsibility**: Bidirectional converter mapping Arabic integers in `[1, 3999]` <-> Roman numerals.
- **API Contract**:
  - `public static String toRoman(int number)`
  - `public static int fromRoman(String roman)`
- **Algorithm & Design Trade-offs**: `toRoman` pairs aligned constant subtractive lookup arrays `VALUES`/`SYMBOLS` (`1000..1`); `fromRoman` subtracts a symbol whenever followed by a larger value (`cur < next`) and adds otherwise.
- **Complexity**: `O(1)` bounded time/space for `toRoman` (`[1, 3999]`), `O(L)` for `fromRoman`.
- **Invariants & Failure Guards**: `toRoman` rejects values outside `[1, 3999]` via `IllegalArgumentException`; `fromRoman` trims/uppercases and rejects null/blank inputs or unmapped symbols.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()` (`1994 <-> "MCMXCIV"`).

### 147. DateIntervalCalculator

- **Source**: [`DateIntervalCalculator.java`](../../programs/collectionsutils/DateIntervalCalculator.java)
- **Architecture & Responsibility**: Domain date utility built on immutable `java.time.LocalDate` and `Period`.
- **API Contract**:
  - `public static long countBusinessDays(LocalDate start, LocalDate end)`
  - `public static int calculateAgeYears(LocalDate birthDate, LocalDate referenceDate)`
- **Algorithm & Design Trade-offs**: Iterates inclusive calendar dates counting non-weekend `DayOfWeek` values (`SATURDAY`/`SUNDAY` excluded) for clarity over short/medium spans, and delegates calendar-accurate age difference (accounting for leap years & month lengths) to `Period.between(...).getYears()`.
- **Complexity**: `O(days)` for `countBusinessDays`, `O(1)` for `calculateAgeYears` and memory.
- **Invariants & Failure Guards**: Rejects nulls or inverted date intervals (`end.isBefore(start)` / `referenceDate.isBefore(birthDate)`) with `IllegalArgumentException`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()`.

### 148. CsvLineParser

- **Source**: [`CsvLineParser.java`](../../programs/collectionsutils/CsvLineParser.java)
- **Architecture & Responsibility**: RFC 4180 single-record CSV tokenizer supporting commas inside quotes and doubled escaped quotes (`""`).
- **API Contract**:
  - `public static List<String> parseLine(String line)`
- **Algorithm & Design Trade-offs**: Single-pass character state machine tracking `inQuotes` (`if (line.charAt(i + 1) == '"')` unescapes `""` -> `"` and advances `i++`) rather than naive `line.split(",")` or brittle backtracking regexes.
- **Complexity**: `O(n)` time and output space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null` input or unclosed trailing quotes (`if (inQuotes)` after loop completion).
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()`.

### 149. UrlQueryParser

- **Source**: [`UrlQueryParser.java`](../../programs/collectionsutils/UrlQueryParser.java)
- **Architecture & Responsibility**: Extracts URL query parameters into an ordered multi-value map with full UTF-8 percent/plus decoding.
- **API Contract**:
  - `public static Map<String, List<String>> parse(String queryOrUrl)`
- **Algorithm & Design Trade-offs**: Accepts either full URLs (`?` delimited) or bare query strings, preserves declaration order via `LinkedHashMap<String, List<String>>` so repeated keys (`tag=a&tag=b`) accumulate in order, and decodes via `URLDecoder.decode(..., StandardCharsets.UTF_8)`.
- **Complexity**: `O(n)` time and parsed parameter storage.
- **Invariants & Failure Guards**: Null/blank input or empty query tails return an empty map; empty pairs (`&&`) are skipped; valueless keys default to `""`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()`.

### 150. StreamStatistics

- **Source**: [`StreamStatistics.java`](../../programs/collectionsutils/StreamStatistics.java)
- **Architecture & Responsibility**: Functional Java Streams analytics pipeline computing category aggregates and top-`N` rankings over immutable `Sale` records.
- **API Contract**:
  - `public record Sale(String category, double amount) {}`
  - `public static Map<String, DoubleSummaryStatistics> summarizeByCategory(List<Sale> sales)`
  - `public static List<Sale> topSales(List<Sale> sales, int limit)`
- **Algorithm & Design Trade-offs**: Uses single-pass `Collectors.groupingBy(Sale::category, Collectors.summarizingDouble(Sale::amount))` to derive count, sum, min, average, and max together without multiple stream passes; `topSales` streams descending sort capped via `.limit(limit)`.
- **Complexity**: `O(n)` `summarizeByCategory`, `O(n log n)` `topSales`; `O(n)` output/map space.
- **Invariants & Failure Guards**: Null/empty `sales` or `limit <= 0` safely return immutable `Map.of()` / `List.of()`.
- **Verification**: Covered in `Batch2Test.testCollectionsUtils()`.
