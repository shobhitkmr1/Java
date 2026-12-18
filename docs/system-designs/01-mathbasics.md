# System Designs — Package 1: Math & Number Theory (`programs/mathbasics/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module provides **10 stateless mathematical and number-theory utilities** designed around overflow protection, arbitrary-precision arithmetic where scalar bounds fall short (`BigInteger`), and `O(1)` auxiliary memory where iterative state suffices.

```mermaid
flowchart LR
    Input["CLI / ProgramSuiteTest"] --> Primes["1. PrimeChecker / 7. LeapYearChecker"]
    Input --> BigNum["2. FactorialCalculator / 3. FibonacciGenerator"]
    Input --> Modular["4. GcdLcmCalculator / 9. PowerCalculator"]
    Input --> Digits["5. PalindromeNumber / 6. ArmstrongNumber / 8. DigitOperations / 10. BaseConverter"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 1 | [`PrimeChecker`](#1-primechecker) | `6k +/- 1` trial division | `O(sqrt(n))` | `O(1)` | [`PrimeChecker.java`](../../programs/mathbasics/PrimeChecker.java) |
| 2 | [`FactorialCalculator`](#2-factorialcalculator) | Iterative `BigInteger` product | `O(n * M(n))` | `O(n log n)` bits | [`FactorialCalculator.java`](../../programs/mathbasics/FactorialCalculator.java) |
| 3 | [`FibonacciGenerator`](#3-fibonaccigenerator) | Two-register `BigInteger` DP | `O(n)` / `O(n^2)` | `O(n)` sequence | [`FibonacciGenerator.java`](../../programs/mathbasics/FibonacciGenerator.java) |
| 4 | [`GcdLcmCalculator`](#4-gcdlcmcalculator) | Euclidean modulo + divide-first | `O(log min(a,b))` | `O(1)` | [`GcdLcmCalculator.java`](../../programs/mathbasics/GcdLcmCalculator.java) |
| 5 | [`PalindromeNumber`](#5-palindromenumber) | Half-digit reversal | `O(log10 n)` | `O(1)` | [`PalindromeNumber.java`](../../programs/mathbasics/PalindromeNumber.java) |
| 6 | [`ArmstrongNumber`](#6-armstrongnumber) | Digit count + power accumulation | `O(log10 n)` | `O(1)` | [`ArmstrongNumber.java`](../../programs/mathbasics/ArmstrongNumber.java) |
| 7 | [`LeapYearChecker`](#7-leapyearchecker) | Gregorian divisibility predicate | `O(1)` | `O(1)` | [`LeapYearChecker.java`](../../programs/mathbasics/LeapYearChecker.java) |
| 8 | [`DigitOperations`](#8-digitoperations) | Base-10 quotient/remainder loop | `O(log10 n)` | `O(1)` | [`DigitOperations.java`](../../programs/mathbasics/DigitOperations.java) |
| 9 | [`PowerCalculator`](#9-powercalculator) | Binary exponentiation + `floorMod` | `O(log |e|)` | `O(1)` | [`PowerCalculator.java`](../../programs/mathbasics/PowerCalculator.java) |
| 10 | [`BaseConverter`](#10-baseconverter) | Repeated radix division (`long`) | `O(log_r |n|)` | `O(log_r |n|)` | [`BaseConverter.java`](../../programs/mathbasics/BaseConverter.java) |

---

### 1. PrimeChecker

- **Source**: [`PrimeChecker.java`](../../programs/mathbasics/PrimeChecker.java)
- **Architecture & Responsibility**: Stateless single-number primality verifier and interval enumerator for `long` candidates.
- **API Contract**:
  - `public static boolean isPrime(long n)`
  - `public static List<Long> primesUpTo(long limit)`
- **Algorithm & Design Trade-offs**: Rejects values `< 2` and multiples of `2` or `3`, then tests divisors `i` and `i + 2` stepping by `6` up to `i * i <= n` (since every prime `> 3` has form `6k +/- 1`). Uses `i * i <= n` instead of `Math.sqrt(n)` to avoid floating-point rounding. For range enumeration over dense intervals, `algorithms.SieveOfEratosthenes` provides faster batch generation.
- **Complexity**: `isPrime` runs in `O(sqrt(n))` time, `O(1)` space; `primesUpTo` runs in `O(n sqrt(n))` time, `O(pi(n))` space.
- **Invariants & Failure Guards**: Values `< 2` cleanly return `false` (`primesUpTo` returns empty list when `limit < 2`).
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`1`, `2`, `29`, `25`, `primesUpTo(10)`).

### 2. FactorialCalculator

- **Source**: [`FactorialCalculator.java`](../../programs/mathbasics/FactorialCalculator.java)
- **Architecture & Responsibility**: Arbitrary-precision iterative factorial calculator avoiding both 64-bit `long` overflow (`21! > Long.MAX_VALUE`) and JVM recursion stack overflow.
- **API Contract**:
  - `public static BigInteger factorial(int n)`
- **Algorithm & Design Trade-offs**: Multiplies `BigInteger.ONE` sequentially from `2` to `n`. Iterative looping ensures constant stack frame depth versus linear recursion.
- **Complexity**: `O(n)` multiplications (`O(n^2 log n)` bit-level worst case); `O(n log n)` bits for the resulting `BigInteger`.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `n < 0`. Returns `BigInteger.ONE` for `0! = 1` and `1! = 1`.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`factorial(0)`, `factorial(5)`, negative-input `checkThrows`).

### 3. FibonacciGenerator

- **Source**: [`FibonacciGenerator.java`](../../programs/mathbasics/FibonacciGenerator.java)
- **Architecture & Responsibility**: Computes exact `n`-th Fibonacci numbers and `0..count-1` prefix lists using `BigInteger`.
- **API Contract**:
  - `public static BigInteger nth(int n)`
  - `public static List<BigInteger> sequence(int count)`
- **Algorithm & Design Trade-offs**: `nth` maintains only `prev` and `curr` registers iteratively (`O(n)` additions), avoiding naive `O(2^n)` recursion. Note `sequence(count)` invokes `nth(i)` in a loop (`O(count^2)` total additions) for stateless reuse over small/moderate sequences.
- **Complexity**: `nth(n)` takes `O(n)` arithmetic steps and `O(F_n_bits)` space; `sequence(count)` takes `O(count^2)` arithmetic steps and `O(count)` list elements.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `n < 0` or `count < 0`.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`nth(0)`, `nth(10)`, `sequence(5)`).

### 4. GcdLcmCalculator

- **Source**: [`GcdLcmCalculator.java`](../../programs/mathbasics/GcdLcmCalculator.java)
- **Architecture & Responsibility**: Computes non-negative Greatest Common Divisor and Least Common Multiple on 64-bit signed integers.
- **API Contract**:
  - `public static long gcd(long a, long b)`
  - `public static long lcm(long a, long b)`
- **Algorithm & Design Trade-offs**: Uses iterative Euclidean division (`x % y`) on `Math.abs` magnitudes rather than subtraction or recursion. `lcm` evaluates `(a / gcd(a, b)) * b` before multiplying to minimize intermediate overflow.
- **Complexity**: `O(log(min(|a|, |b|)))` time, `O(1)` auxiliary space.
- **Invariants & Failure Guards**: Handles negative operands cleanly via `Math.abs`; short-circuits `lcm(0, b)` / `lcm(a, 0)` to `0` before dividing by `gcd`.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`gcd(-48, 18) == 6`, `lcm(12, 18) == 36`, `lcm(0, 15) == 0`).

### 5. PalindromeNumber

- **Source**: [`PalindromeNumber.java`](../../programs/mathbasics/PalindromeNumber.java)
- **Architecture & Responsibility**: Determines numeric palindrome symmetry for signed `long` inputs without converting to `String`.
- **API Contract**:
  - `public static boolean isPalindrome(long n)`
- **Algorithm & Design Trade-offs**: Reverses only the lower half of digits (`while (remaining > reversedHalf)`) and compares `remaining == reversedHalf || remaining == reversedHalf / 10` (for odd digit counts), eliminating `StringBuilder` allocations and preventing full-number overflow on large inputs.
- **Complexity**: `O(log10 n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Immediately rejects negative numbers (`n < 0`) and non-zero trailing zeroes (`n % 10 == 0 && n != 0`); `0` correctly returns `true`.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`12321`, `-121`, `10`).

### 6. ArmstrongNumber

- **Source**: [`ArmstrongNumber.java`](../../programs/mathbasics/ArmstrongNumber.java)
- **Architecture & Responsibility**: Verifies whether a non-negative `int` equals the sum of its decimal digits raised to the power of its digit count.
- **API Contract**:
  - `public static boolean isArmstrong(int n)`
- **Algorithm & Design Trade-offs**: Computes digit count via `(int) Math.log10(n) + 1` (defaulting `0` to `1` digit) and accumulates digit powers into a 64-bit `long sum` via `Math.round(Math.pow(digit, digits))` before equality comparison.
- **Complexity**: `O(log10 n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Negative inputs return `false`; accumulating in `long` protects against intermediate `int` overflow.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`153`, `0`, `154`).

### 7. LeapYearChecker

- **Source**: [`LeapYearChecker.java`](../../programs/mathbasics/LeapYearChecker.java)
- **Architecture & Responsibility**: Constant-time Gregorian leap-year validator.
- **API Contract**:
  - `public static boolean isLeapYear(int year)`
- **Algorithm & Design Trade-offs**: Evaluates `(year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)` directly rather than allocating `java.time.Year`.
- **Complexity**: `O(1)` time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `year <= 0`.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`2000`, `2024`, `1900`).

### 8. DigitOperations

- **Source**: [`DigitOperations.java`](../../programs/mathbasics/DigitOperations.java)
- **Architecture & Responsibility**: Base-10 digit analyzer and overflow-checked 32-bit signed integer reverser.
- **API Contract**:
  - `public static int countDigits(long n)`
  - `public static int sumDigits(long n)`
  - `public static int reverseNumber(int n)`
- **Algorithm & Design Trade-offs**: `countDigits` and `sumDigits` strip digits iteratively from `Math.abs(n)` with `n == 0` handled explicitly as `1` digit. `reverseNumber` accumulates in a 64-bit `long reversed` and preserves sign naturally through Java's truncated `% 10` remainder.
- **Complexity**: `O(log10 |n|)` time, `O(1)` space.
- **Invariants & Failure Guards**: `reverseNumber` checks `reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE` and throws `ArithmeticException` instead of silently wrapping.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`countDigits(0)`, `countDigits(-999)`, `sumDigits(-1234)`, `reverseNumber(-120)`).

### 9. PowerCalculator

- **Source**: [`PowerCalculator.java`](../../programs/mathbasics/PowerCalculator.java)
- **Architecture & Responsibility**: Fast exponentiation by squaring for both IEEE-754 floating-point powers (including negative exponents) and exact integer modular powers.
- **API Contract**:
  - `public static double fastPow(double base, int exponent)`
  - `public static long modPow(long base, long exponent, long modulus)`
- **Algorithm & Design Trade-offs**: Promotes `int exponent` to `long exp` in `fastPow` so negating `Integer.MIN_VALUE` never overflows, inverting `base = 1.0 / base` when negative. `modPow` uses `Math.floorMod(base, modulus)` so negative bases produce canonical non-negative residues.
- **Complexity**: `O(log |exponent|)` time, `O(1)` space.
- **Invariants & Failure Guards**: `modPow` throws `IllegalArgumentException` if `modulus <= 0 || exponent < 0`, and short-circuits `modulus == 1` to `0`.
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`fastPow(2, -2)`, `modPow(3, 13, 7)`).

### 10. BaseConverter

- **Source**: [`BaseConverter.java`](../../programs/mathbasics/BaseConverter.java)
- **Architecture & Responsibility**: Radix formatter (`2..16`) and binary string parser using uppercase hex alphabet `"0123456789ABCDEF"`.
- **API Contract**:
  - `public static String toBase(int decimal, int radix)`
  - `public static int fromBinary(String binary)`
- **Algorithm & Design Trade-offs**: Widens `decimal` to `long value = Math.abs((long) decimal)` before repeated `% radix` extraction and `StringBuilder.reverse()`, safely formatting `Integer.MIN_VALUE` without overflow. `fromBinary` trims input and delegates to `Integer.parseInt(..., 2)`.
- **Complexity**: `O(log_radix |decimal|)` time and output space for `toBase`; `O(L)` for `fromBinary`.
- **Invariants & Failure Guards**: `toBase` throws `IllegalArgumentException` when `radix < 2 || radix > 16`. `fromBinary` throws `IllegalArgumentException` for `null` or blank strings (and standard `NumberFormatException` on invalid digits).
- **Verification**: Covered in `ProgramSuiteTest.testMathBasics()` (`toBase(255, 16)`, `toBase(-5, 2)`, `fromBinary("1010")`).
