# System Designs — Package 2: Strings & Text Processing (`programs/strings/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 Unicode-aware string utilities** emphasizing null safety, `O(n)` linear passes, deterministic map ordering (`LinkedHashMap`), and bounded character/code-point abstractions.

```mermaid
flowchart LR
    Text["Input String / String[]"] --> Scan["Two-Pointer & Vertical Scan: 12. PalindromeString / 18. StringCompressor / 20. LongestCommonPrefix"]
    Text --> CP["Unicode Code Points: 11. StringReverser / 13. AnagramChecker"]
    Text --> Maps["Frequency Maps: 15. WordFrequencyCounter / 16. FirstNonRepeatingChar"]
    Text --> Struct["Stack & Analysis: 14. VowelConsonantCounter / 17. TitleCaseFormatter / 19. BalancedBrackets"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 11 | [`StringReverser`](#11-stringreverser) | Code-point array reversal | `O(n)` | `O(n)` | [`StringReverser.java`](../../programs/strings/StringReverser.java) |
| 12 | [`PalindromeString`](#12-palindromestring) | Two-pointer alphanumeric filter | `O(n)` | `O(1)` | [`PalindromeString.java`](../../programs/strings/PalindromeString.java) |
| 13 | [`AnagramChecker`](#13-anagramchecker) | Code-point frequency subtraction | `O(n + m)` | `O(k)` distinct cp | [`AnagramChecker.java`](../../programs/strings/AnagramChecker.java) |
| 14 | [`VowelConsonantCounter`](#14-vowelconsonantcounter) | Single-pass classifier + `record` | `O(n)` | `O(1)` | [`VowelConsonantCounter.java`](../../programs/strings/VowelConsonantCounter.java) |
| 15 | [`WordFrequencyCounter`](#15-wordfrequencycounter) | Regex tokenization + `LinkedHashMap` | `O(n)` | `O(w)` words | [`WordFrequencyCounter.java`](../../programs/strings/WordFrequencyCounter.java) |
| 16 | [`FirstNonRepeatingChar`](#16-firstnonrepeatingchar) | Two-pass `LinkedHashMap` | `O(n)` | `O(k)` distinct | [`FirstNonRepeatingChar.java`](../../programs/strings/FirstNonRepeatingChar.java) |
| 17 | [`TitleCaseFormatter`](#17-titlecaseformatter) | Whitespace split + `Locale.ROOT` | `O(n)` | `O(n)` | [`TitleCaseFormatter.java`](../../programs/strings/TitleCaseFormatter.java) |
| 18 | [`StringCompressor`](#18-stringcompressor) | Run-length encoding with fallback | `O(n)` | `O(n)` | [`StringCompressor.java`](../../programs/strings/StringCompressor.java) |
| 19 | [`BalancedBrackets`](#19-balancedbrackets) | `ArrayDeque` delimiter stack | `O(n)` | `O(n)` | [`BalancedBrackets.java`](../../programs/strings/BalancedBrackets.java) |
| 20 | [`LongestCommonPrefix`](#20-longestcommonprefix) | Column-by-column vertical scan | `O(S)` total chars | `O(1)` extra | [`LongestCommonPrefix.java`](../../programs/strings/LongestCommonPrefix.java) |

---

### 11. StringReverser

- **Source**: [`StringReverser.java`](../../programs/strings/StringReverser.java)
- **Architecture & Responsibility**: Reverses arbitrary UTF-16 `String` values without splitting UTF-16 surrogate pairs (emojis, supplementary scripts).
- **API Contract**:
  - `public static String reverse(String input)`
- **Algorithm & Design Trade-offs**: Extracts Unicode code points via `input.codePoints().toArray()` and appends backwards with `StringBuilder.appendCodePoint`, rather than raw `char` swapping which can corrupt supplementary characters.
- **Complexity**: `O(n)` time and `O(n)` auxiliary space.
- **Invariants & Failure Guards**: Preserves `null` input by returning `null` directly (no NPE).
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`reverse("Java")`).

### 12. PalindromeString

- **Source**: [`PalindromeString.java`](../../programs/strings/PalindromeString.java)
- **Architecture & Responsibility**: Case-insensitive alphanumeric phrase palindrome validator.
- **API Contract**:
  - `public static boolean isPalindrome(String input)`
- **Algorithm & Design Trade-offs**: Two pointers (`left`, `right`) skip non-`Character.isLetterOrDigit` punctuation/spaces in-place and compare `Character.toLowerCase`, avoiding allocating a sanitized intermediate string.
- **Complexity**: `O(n)` single pass, `O(1)` auxiliary space.
- **Invariants & Failure Guards**: Returns `false` if `input == null`; empty/punctuation-only non-null strings return `true`.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`"A man, a plan, a canal: Panama"`, `"Java"`).

### 13. AnagramChecker

- **Source**: [`AnagramChecker.java`](../../programs/strings/AnagramChecker.java)
- **Architecture & Responsibility**: Checks whether two strings are anagrams while ignoring whitespace and case, across full Unicode code points.
- **API Contract**:
  - `public static boolean areAnagrams(String first, String second)`
- **Algorithm & Design Trade-offs**: Counts non-whitespace lowercased code points from `first` into `Map<Integer, Integer>`, then decrements frequencies and `remaining[0]` while scanning `second`. Hashing supports arbitrary Unicode scripts rather than a fixed `int[26]` ASCII table.
- **Complexity**: `O(n + m)` time, `O(k)` space where `k` is unique code points.
- **Invariants & Failure Guards**: Returns `false` when either argument is `null`; fails immediately when an unseen/exhausted code point occurs or leftover count `remaining[0] != 0`.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`"Dormitory"` / `"Dirty room"`, `"Java"` / `"Lava"`).

### 14. VowelConsonantCounter

- **Source**: [`VowelConsonantCounter.java`](../../programs/strings/VowelConsonantCounter.java)
- **Architecture & Responsibility**: Character classifier returning structured counts via an immutable Java 17 `record`.
- **API Contract**:
  - `public record TextStats(int vowels, int consonants, int digits, int whitespace) {}`
  - `public static TextStats analyze(String input)`
- **Algorithm & Design Trade-offs**: Single scan classifies letters (`aeiou` vs others), digits, and whitespace (`Character.isWhitespace`). Using a Java `record` gives immutable value semantics and readable output without boilerplate.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Null input yields `new TextStats(0, 0, 0, 0)`; non-alphanumeric punctuation is safely ignored without failing.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`analyze("Java 21!")`).

### 15. WordFrequencyCounter

- **Source**: [`WordFrequencyCounter.java`](../../programs/strings/WordFrequencyCounter.java)
- **Architecture & Responsibility**: Tokenizes freeform text and counts case-folded words in deterministic encounter order.
- **API Contract**:
  - `public static Map<String, Integer> countWords(String text)`
- **Algorithm & Design Trade-offs**: Lowercases with `Locale.ROOT`, splits on Unicode non-word boundaries `[^\\p{L}\\p{N}]+`, and accumulates counts via `Map.merge(..., 1, Integer::sum)` into a `LinkedHashMap` to preserve first-seen word order.
- **Complexity**: `O(n)` time, `O(n)` space for tokens and map entries.
- **Invariants & Failure Guards**: Returns an empty map on `null` or blank text; skips empty tokens produced by leading/trailing delimiters.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`countWords("Java and java!")`).

### 16. FirstNonRepeatingChar

- **Source**: [`FirstNonRepeatingChar.java`](../../programs/strings/FirstNonRepeatingChar.java)
- **Architecture & Responsibility**: Locates the earliest non-repeating `char` in a string without nullable sentinel characters.
- **API Contract**:
  - `public static Optional<Character> findFirstUnique(String input)`
- **Algorithm & Design Trade-offs**: Records counts in a `LinkedHashMap<Character, Integer>`, preserving insertion order so the second pass only iterates distinct characters rather than re-scanning the full input string. Returns `Optional<Character>` to make "none found" explicit.
- **Complexity**: `O(n)` time, `O(k)` space (`k` distinct characters).
- **Invariants & Failure Guards**: Returns `Optional.empty()` on `null`, empty input, or when every character repeats (`"aabb"`).
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`"swiss"` -> `'w'`, `"aabb"` -> empty).

### 17. TitleCaseFormatter

- **Source**: [`TitleCaseFormatter.java`](../../programs/strings/TitleCaseFormatter.java)
- **Architecture & Responsibility**: Collapses runs of whitespace and formats each token in Title Case (`Locale.ROOT`).
- **API Contract**:
  - `public static String toTitleCase(String input)`
- **Algorithm & Design Trade-offs**: Trims outer whitespace, splits on `\\s+`, lowercases each token with `Locale.ROOT` (avoiding locale-specific Turkic `I` bugs), and capitalizes `charAt(0)`.
- **Complexity**: `O(n)` time, `O(n)` space.
- **Invariants & Failure Guards**: Returns `""` on `null` or blank strings; skips zero-length splits safely.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`"  clean   JAVA  code "` -> `"Clean Java Code"`).

### 18. StringCompressor

- **Source**: [`StringCompressor.java`](../../programs/strings/StringCompressor.java)
- **Architecture & Responsibility**: Compresses adjacent identical characters via run-length encoding while guaranteeing zero length expansion.
- **API Contract**:
  - `public static String compress(String input)`
- **Algorithm & Design Trade-offs**: Sweeps once from `1..input.length()`, flushing `(char, runLength)` at run boundaries (or end-of-string), then compares `compressed.length() < input.length()` to return the shorter representation.
- **Complexity**: `O(n)` time, `O(n)` space.
- **Invariants & Failure Guards**: `null` returns `""`; strings of length `<= 2` short-circuit immediately since RLE cannot shorten them; `"abc"` returns `"abc"` rather than `"a1b1c1"`.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`"aabcccccaaa"` -> `"a2b1c5a3"`, `"abc"` -> `"abc"`).

### 19. BalancedBrackets

- **Source**: [`BalancedBrackets.java`](../../programs/strings/BalancedBrackets.java)
- **Architecture & Responsibility**: Expression delimiter validator for `()`, `[]`, and `{}`.
- **API Contract**:
  - `public static boolean isBalanced(String expr)`
- **Algorithm & Design Trade-offs**: Uses `ArrayDeque<Character>` (faster and unsynchronized compared to legacy `java.util.Stack`) and an immutable `Map<Character, Character>` lookup table (`MATCHING_OPEN`). Non-bracket characters are ignored cleanly.
- **Complexity**: `O(n)` time, `O(n)` worst-case stack space.
- **Invariants & Failure Guards**: Returns `false` for `null`, mismatched closing brackets, underflow on closing delimiter, or unclosed opening brackets remaining at end of input.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`"{[()]}"` vs `"{[(])}"`).

### 20. LongestCommonPrefix

- **Source**: [`LongestCommonPrefix.java`](../../programs/strings/LongestCommonPrefix.java)
- **Architecture & Responsibility**: Finds the longest prefix shared across an array of strings.
- **API Contract**:
  - `public static String findLongestPrefix(String[] words)`
- **Algorithm & Design Trade-offs**: Vertical column scanning compares column `col` of `words[0]` against every subsequent string `words[1..m-1]`, halting immediately at the first mismatch or shorter word instead of sorting the array in `O(m log m)`.
- **Complexity**: `O(S)` worst-case character comparisons where `S` is total characters (`O(n * L_min)`), `O(1)` extra space.
- **Invariants & Failure Guards**: Empty/null arrays or a `null` element at `words[0]` or any `words[row]` safely terminate with `""` or truncated prefix `first.substring(0, col)`.
- **Verification**: Covered in `ProgramSuiteTest.testStrings()` (`{"flower", "flow", "flight"}` -> `"fl"`).
