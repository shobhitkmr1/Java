# System Designs — Package 8: Bit Manipulation (`programs/bitmanipulation/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module demonstrates **10 word-level bit manipulation techniques** replacing hash sets, loops, and branches with constant-time bitmasks (`&`, `|`, `^`, `>>>`, `n & (n - 1)`), XOR partitioning, and divide-and-conquer parallel swaps.

```mermaid
flowchart LR
    BM["bitmanipulation Package"] --> O1["O(1) Word Bit-Tricks: 72. PowerOfTwoChecker / 74. BitSwapper / 76. ReverseBits / 77. BitwiseRangeAnd / 79. HammingDistance"]
    BM --> Kernighan["Set-Bit Loops: 71. CountSetBits / 78. GrayCodeGenerator"]
    BM --> XOR["XOR Algebra: 73. SingleNumberFinder / 75. MissingAndRepeating / 80. SubsetXorSum"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 71 | [`CountSetBits`](#71-countsetbits) | Brian Kernighan `n & (n - 1)` | `O(popcount)` (`<= 32`) | `O(1)` | [`CountSetBits.java`](../../programs/bitmanipulation/CountSetBits.java) |
| 72 | [`PowerOfTwoChecker`](#72-poweroftwochecker) | Bitwise identity + `0x55555555` | `O(1)` | `O(1)` | [`PowerOfTwoChecker.java`](../../programs/bitmanipulation/PowerOfTwoChecker.java) |
| 73 | [`SingleNumberFinder`](#73-singlenumberfinder) | XOR cancellation & `diffBit` split | `O(n)` | `O(1)` | [`SingleNumberFinder.java`](../../programs/bitmanipulation/SingleNumberFinder.java) |
| 74 | [`BitSwapper`](#74-bitswapper) | Even/odd mask shifts (`0xAA`/`0x55`) | `O(1)` | `O(1)` | [`BitSwapper.java`](../../programs/bitmanipulation/BitSwapper.java) |
| 75 | [`MissingAndRepeating`](#75-missingandrepeating) | XOR parity bucket split | `O(n)` | `O(1)` | [`MissingAndRepeating.java`](../../programs/bitmanipulation/MissingAndRepeating.java) |
| 76 | [`ReverseBits`](#76-reversebits) | 5-step mask-and-swap butterfly | `O(1)` | `O(1)` | [`ReverseBits.java`](../../programs/bitmanipulation/ReverseBits.java) |
| 77 | [`BitwiseRangeAnd`](#77-bitwiserangeand) | Longest common binary prefix | `O(log2(right))` (`<= 31`) | `O(1)` | [`BitwiseRangeAnd.java`](../../programs/bitmanipulation/BitwiseRangeAnd.java) |
| 78 | [`GrayCodeGenerator`](#78-graycodegenerator) | Formula `i ^ (i >> 1)` | `O(2^n)` | `O(2^n)` list | [`GrayCodeGenerator.java`](../../programs/bitmanipulation/GrayCodeGenerator.java) |
| 79 | [`HammingDistance`](#79-hammingdistance) | `Integer.bitCount(a ^ b)` | `O(1)` | `O(1)` | [`HammingDistance.java`](../../programs/bitmanipulation/HammingDistance.java) |
| 80 | [`SubsetXorSum`](#80-subsetxorsum) | Combinatorial bit-OR closed form | `O(n)` | `O(1)` | [`SubsetXorSum.java`](../../programs/bitmanipulation/SubsetXorSum.java) |

---

### 71. CountSetBits

- **Source**: [`CountSetBits.java`](../../programs/bitmanipulation/CountSetBits.java)
- **Architecture & Responsibility**: Counts 1-bits in a 32-bit two's complement integer.
- **API Contract**:
  - `public static int countOnes(int n)`
- **Algorithm & Design Trade-offs**: Uses Brian Kernighan's `val &= (val - 1)` loop which clears the lowest set bit per iteration, executing proportional to Hamming weight `k <= 32` rather than a fixed 32-shift scan, and terminates accurately for negative numbers too (`while (val != 0)`).
- **Complexity**: `O(k)` (`O(1)` worst-case 32 iterations), `O(1)` space.
- **Invariants & Failure Guards**: `0` executes zero iterations returning `0`; `-1` returns `32`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`countOnes(29) == 4`).

### 72. PowerOfTwoChecker

- **Source**: [`PowerOfTwoChecker.java`](../../programs/bitmanipulation/PowerOfTwoChecker.java)
- **Architecture & Responsibility**: Constant-time predicates checking exact powers of 2 (`long`) and 4 (`int`).
- **API Contract**:
  - `public static boolean isPowerOfTwo(long n)`
  - `public static boolean isPowerOfFour(int n)`
- **Algorithm & Design Trade-offs**: Combines `n > 0` with single-bit identity `(n & (n - 1)) == 0`; `isPowerOfFour` adds mask `(n & 0x55555555) != 0` ensuring the unique set bit sits at an even power index (`0, 2, 4, ...`), avoiding `Math.log` precision issues.
- **Complexity**: `O(1)` time and space.
- **Invariants & Failure Guards**: Zero and negative values (including `Long.MIN_VALUE`) safely return `false` due to `n > 0`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`16` vs `8`).

### 73. SingleNumberFinder

- **Source**: [`SingleNumberFinder.java`](../../programs/bitmanipulation/SingleNumberFinder.java)
- **Architecture & Responsibility**: Locates one unique value or two distinct unique values when all other array entries occur in pairs.
- **API Contract**:
  - `public static int findSingle(int[] nums)`
  - `public static int[] findTwoSingles(int[] nums)`
- **Algorithm & Design Trade-offs**: `findSingle` XOR-reduces the entire array (`x ^ x == 0`). `findTwoSingles` extracts the lowest differing bit `diffBit = xorAll & -xorAll` to split elements into two groups canceling pairs cleanly into `[min(a,b), max(a,b)]` with `O(1)` auxiliary space.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: `findSingle` throws `IllegalArgumentException` if `nums == null || nums.length == 0`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()`.

### 74. BitSwapper

- **Source**: [`BitSwapper.java`](../../programs/bitmanipulation/BitSwapper.java)
- **Architecture & Responsibility**: Swaps adjacent even (`0, 2, ..., 30`) and odd (`1, 3, ..., 31`) bit positions in a 32-bit `int`.
- **API Contract**:
  - `public static int swapEvenOddBits(int n)`
- **Algorithm & Design Trade-offs**: Masks odd-indexed bit positions (`0xAAAAAAAA`) with unsigned right shift `>>> 1` (preventing sign-bit extension!) OR'd with even-indexed positions (`0x55555555`) shifted left `<< 1`.
- **Complexity**: `O(1)` time and space (3 bitwise ops + 2 shifts).
- **Invariants & Failure Guards**: Unsigned `>>> 1` preserves clean zero-fill for negative inputs with bit 31 set.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`swapEvenOddBits(23) == 43`).

### 75. MissingAndRepeating

- **Source**: [`MissingAndRepeating.java`](../../programs/bitmanipulation/MissingAndRepeating.java)
- **Architecture & Responsibility**: Identifies `[missing, repeating]` in a length-`n` array representing `1..n` without modifying the input array or risking sum-of-squares overflow.
- **API Contract**:
  - `public static int[] find(int[] nums)`
- **Algorithm & Design Trade-offs**: XORs all `nums[i]` and `1..n` to obtain `missing ^ repeating`, partitions both actual values and expected `1..n` along `setBit = xor & -xor` into `bucket0`/`bucket1`, and disambiguates which bucket is repeating by a linear containment check.
- **Complexity**: `O(n)` time, `O(1)` auxiliary space.
- **Invariants & Failure Guards**: Rejects `null` or empty arrays with `IllegalArgumentException`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`{3, 1, 2, 5, 3}` -> `{4, 3}`).

### 76. ReverseBits

- **Source**: [`ReverseBits.java`](../../programs/bitmanipulation/ReverseBits.java)
- **Architecture & Responsibility**: Reverses all 32 bit positions of a signed `int` without looping 32 times.
- **API Contract**:
  - `public static int reverse32(int n)`
- **Algorithm & Design Trade-offs**: Performs log2(32) = 5 parallel divide-and-conquer mask-and-swap stages (16-bit halves, 8-bit bytes, 4-bit nibbles, 2-bit pairs, 1-bit adjacents) using unsigned `>>>` shifts.
- **Complexity**: `O(1)` fixed latency (constant 5 steps), `O(1)` space.
- **Invariants & Failure Guards**: Preserves sign bit symmetry safely via unsigned right shift `>>>`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`reverse32(43261596) == 964176192`).

### 77. BitwiseRangeAnd

- **Source**: [`BitwiseRangeAnd.java`](../../programs/bitmanipulation/BitwiseRangeAnd.java)
- **Architecture & Responsibility**: Evaluates bitwise AND across every integer `i in [left, right]` without iterating the range.
- **API Contract**:
  - `public static int rangeBitwiseAnd(int left, int right)`
- **Algorithm & Design Trade-offs**: Right-shifts `left` and `right` until they converge on their shared binary prefix (since any lower differing bit flips across consecutive numbers `[left, right]`, ANDing to `0`), then shifts left by the shift count.
- **Complexity**: `O(1)` (`<= 31` bit shifts), `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `left < 0 || right < left`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`rangeBitwiseAnd(5, 7) == 4`).

### 78. GrayCodeGenerator

- **Source**: [`GrayCodeGenerator.java`](../../programs/bitmanipulation/GrayCodeGenerator.java)
- **Architecture & Responsibility**: Generates a reflected `n`-bit Gray code where consecutive integers differ by 1 bit.
- **API Contract**:
  - `public static List<Integer> generate(int n)`
- **Algorithm & Design Trade-offs**: Directly evaluates `i ^ (i >> 1)` for `i in [0, 2^n - 1]` into a pre-sized `ArrayList<>(1 << n)` rather than multi-pass prefix reflection allocations.
- **Complexity**: `O(2^n)` time and `O(2^n)` output list space.
- **Invariants & Failure Guards**: Bounds `n` to `[0, 20]` (`IllegalArgumentException` outside) to guard against heap exhaustion / `1 << n` int overflow (`n == 0` -> `[0]`).
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`generate(2)` -> `[0, 1, 3, 2]`).

### 79. HammingDistance

- **Source**: [`HammingDistance.java`](../../programs/bitmanipulation/HammingDistance.java)
- **Architecture & Responsibility**: Computes bit-level Hamming distance between two 32-bit integers.
- **API Contract**:
  - `public static int distance(int a, int b)`
- **Algorithm & Design Trade-offs**: Delegates population count to `Integer.bitCount(a ^ b)` so modern JVMs lower it to CPU `POPCNT` intrinsics.
- **Complexity**: `O(1)` time and space.
- **Invariants & Failure Guards**: Works across signed negative values identically because `a ^ b` captures all 32 differing bit positions.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`distance(1, 4) == 2`).

### 80. SubsetXorSum

- **Source**: [`SubsetXorSum.java`](../../programs/bitmanipulation/SubsetXorSum.java)
- **Architecture & Responsibility**: Computes the sum of XOR totals over all `2^n` subsets of `nums` in linear time.
- **API Contract**:
  - `public static int sumAllSubsetXors(int[] nums)`
- **Algorithm & Design Trade-offs**: Exploits symmetry: if bit `b` is present in any element of `nums`, it contributes `1` in exactly half (`2^(n-1)`) of all subsets. ORing all elements (`orAll`) and shifting left by `nums.length - 1` avoids `O(2^n)` subset enumeration.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Null or empty arrays safely return `0`.
- **Verification**: Covered in `Batch1Test.testBitManipulation()` (`{5, 1, 6}` -> `28`).
