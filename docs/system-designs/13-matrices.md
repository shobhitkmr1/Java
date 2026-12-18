# System Designs — Package 13: Matrices & Grid BFS (`programs/matrices/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 2D grid and matrix algorithms**, emphasizing iterative `ArrayDeque` BFS (eliminating stack overflow on large grids), boundary-safe traversal indices, `O(1)` in-place space marking, and staircase matrix search.

```mermaid
flowchart LR
    MX["matrices Package"] --> InPlace["In-Place Transforms: 122. RotateMatrix90 / 123. SetMatrixZeroes"]
    MX --> Walk["Deterministic Matrix Walks: 121. SpiralMatrix / 124. SearchSortedMatrix / 128. DiagonalTraverse"]
    MX --> BFS["Iterative Grid BFS: 125. NumberOfIslands / 126. FloodFill / 127. RottingOranges"]
    MX --> Validation["Structure & Combinatorics: 129. ValidSudoku / 130. PascalsTriangle"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 121 | [`SpiralMatrix`](#121-spiralmatrix) | Shrinking 4-edge boundary loop | `O(m * n)` | `O(m * n)` output | [`SpiralMatrix.java`](../../programs/matrices/SpiralMatrix.java) |
| 122 | [`RotateMatrix90`](#122-rotatematrix90) | In-place transpose + row reverse | `O(n^2)` | `O(1)` | [`RotateMatrix90.java`](../../programs/matrices/RotateMatrix90.java) |
| 123 | [`SetMatrixZeroes`](#123-setmatrixzeroes) | Row/col-0 markers + `firstColZero` | `O(m * n)` | `O(1)` | [`SetMatrixZeroes.java`](../../programs/matrices/SetMatrixZeroes.java) |
| 124 | [`SearchSortedMatrix`](#124-searchsortedmatrix) | Top-right staircase prune | `O(m + n)` | `O(1)` | [`SearchSortedMatrix.java`](../../programs/matrices/SearchSortedMatrix.java) |
| 125 | [`NumberOfIslands`](#125-numberofislands) | Iterative BFS + `visited[][]` | `O(R * C)` | `O(R * C)` | [`NumberOfIslands.java`](../../programs/matrices/NumberOfIslands.java) |
| 126 | [`FloodFill`](#126-floodfill) | Early-exit 4-way iterative BFS | `O(R * C)` | `O(R * C)` queue | [`FloodFill.java`](../../programs/matrices/FloodFill.java) |
| 127 | [`RottingOranges`](#127-rottingoranges) | Non-mutating multi-source BFS | `O(R * C)` | `O(R * C)` | [`RottingOranges.java`](../../programs/matrices/RottingOranges.java) |
| 128 | [`DiagonalTraverse`](#128-diagonaltraverse) | Parity `(r + c) % 2` edge turns | `O(m * n)` | `O(m * n)` output | [`DiagonalTraverse.java`](../../programs/matrices/DiagonalTraverse.java) |
| 129 | [`ValidSudoku`](#129-validsudoku) | Single-pass row/col/box `HashSet` | `O(1)` (`9x9`) | `O(1)` | [`ValidSudoku.java`](../../programs/matrices/ValidSudoku.java) |
| 130 | [`PascalsTriangle`](#130-pascalstriangle) | Row-by-row additive buildup | `O(numRows^2)` | `O(numRows^2)` | [`PascalsTriangle.java`](../../programs/matrices/PascalsTriangle.java) |

---

### 121. SpiralMatrix

- **Source**: [`SpiralMatrix.java`](../../programs/matrices/SpiralMatrix.java)
- **Architecture & Responsibility**: Collects elements of an `m x n` rectangle in clockwise perimeter-peeling order.
- **API Contract**:
  - `public static List<Integer> spiralOrder(int[][] matrix)`
- **Algorithm & Design Trade-offs**: Updates `top`, `right`, `bottom`, `left` cursors per layer and re-checks `if (top <= bottom)` and `if (left <= right)` before reverse sweeps so thin non-square rectangles (`1 x n` or `m x 1`) never double-emit cells.
- **Complexity**: `O(m * n)` time, `O(1)` extra space beyond returned `List<Integer>`.
- **Invariants & Failure Guards**: Null/empty/0-col matrices safely return empty list.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 122. RotateMatrix90

- **Source**: [`RotateMatrix90.java`](../../programs/matrices/RotateMatrix90.java)
- **Architecture & Responsibility**: Rotates an `n x n` integer matrix 90 degrees clockwise in-place.
- **API Contract**:
  - `public static int[][] rotateClockwise(int[][] matrix)`
- **Algorithm & Design Trade-offs**: Factors 90-degree CW rotation into transpose across the main diagonal (`matrix[r][c] <-> matrix[c][r]`) followed by horizontal reversal per row (`c` <-> `n - 1 - c`), cleaner and less error-prone than 4-way corner cycle indexing.
- **Complexity**: `O(n^2)` time, `O(1)` extra space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `matrix == null || matrix.length == 0 || matrix.length != matrix[0].length`.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 123. SetMatrixZeroes

- **Source**: [`SetMatrixZeroes.java`](../../programs/matrices/SetMatrixZeroes.java)
- **Architecture & Responsibility**: Zeroes every row and column containing a `0` using constant auxiliary memory.
- **API Contract**:
  - `public static int[][] setZeroes(int[][] matrix)`
- **Algorithm & Design Trade-offs**: Uses row `0` and column `0` as in-matrix flag arrays alongside a single boolean `firstColZero` (preventing collision on `[0][0]`), then applies zeroes strictly bottom-up (`r = rows - 1..0`, `c = cols - 1..1`) so marker cells are preserved until all dependent cells are processed.
- **Complexity**: `O(rows * cols)` time, `O(1)` auxiliary space.
- **Invariants & Failure Guards**: Null or empty matrices return unchanged immediately.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 124. SearchSortedMatrix

- **Source**: [`SearchSortedMatrix.java`](../../programs/matrices/SearchSortedMatrix.java)
- **Architecture & Responsibility**: Membership check in matrices sorted ascending left-to-right and top-to-bottom.
- **API Contract**:
  - `public static boolean contains(int[][] matrix, int target)`
- **Algorithm & Design Trade-offs**: Starts at top-right corner `(0, cols - 1)` where stepping left monotonically decreases values and stepping down monotonically increases values, eliminating one row or column per comparison without binary-searching rows (`O(m log n)`).
- **Complexity**: `O(m + n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Returns `false` on `null` or empty matrices.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 125. NumberOfIslands

- **Source**: [`NumberOfIslands.java`](../../programs/matrices/NumberOfIslands.java)
- **Architecture & Responsibility**: Counts 4-directionally connected `'1'` components while leaving the caller's grid unmodified.
- **API Contract**:
  - `public static int countIslands(char[][] grid)`
- **Algorithm & Design Trade-offs**: Uses iterative `ArrayDeque` BFS and a `boolean[][] visited` bitmap (marks `visited` at enqueue time to prevent duplicate queue inserts) rather than recursive DFS (avoids `StackOverflowError` on large serpentine grids) or destructive grid mutation.
- **Complexity**: `O(rows * cols)` time and `visited`/queue space.
- **Invariants & Failure Guards**: Null or empty grids safely yield `0`.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 126. FloodFill

- **Source**: [`FloodFill.java`](../../programs/matrices/FloodFill.java)
- **Architecture & Responsibility**: Mutates all 4-connected cells matching `image[sr][sc]` to `newColor`.
- **API Contract**:
  - `public static int[][] fill(int[][] image, int sr, int sc, int newColor)`
- **Algorithm & Design Trade-offs**: Iterative `ArrayDeque` BFS avoids recursion overflow; critically short-circuits immediately `if (original == newColor)` so already-colored pixels do not re-trigger unbounded recoloring loops.
- **Complexity**: `O(rows * cols)` worst-case time and queue space.
- **Invariants & Failure Guards**: Null/empty grids or no-op recolors return `image` immediately.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 127. RottingOranges

- **Source**: [`RottingOranges.java`](../../programs/matrices/RottingOranges.java)
- **Architecture & Responsibility**: Computes minimum discrete elapsed minutes before all fresh (`1`) oranges become adjacent to rotting (`2`) oranges.
- **API Contract**:
  - `public static int minutesToRot(int[][] grid)`
- **Algorithm & Design Trade-offs**: Clones `grid` into `copy`, seeds multi-source `ArrayDeque` simultaneously with all initial rotten coordinates while counting `fresh`, and processes level-by-level rounds (`while (!queue.isEmpty() && fresh > 0)`), accurately modeling parallel wave propagation without mutating caller input.
- **Complexity**: `O(rows * cols)` time and copy/queue space.
- **Invariants & Failure Guards**: Null/empty or zero-fresh grids return `0`; unreachable surviving `fresh > 0` returns `-1`.
- **Verification**: Covered in `Batch2Test.testMatrices()` (`4`).

### 128. DiagonalTraverse

- **Source**: [`DiagonalTraverse.java`](../../programs/matrices/DiagonalTraverse.java)
- **Architecture & Responsibility**: Flattens an `m x n` grid alternating up-right and down-left along diagonals.
- **API Contract**:
  - `public static int[] findDiagonalOrder(int[][] mat)`
- **Algorithm & Design Trade-offs**: Uses diagonal parity `(r + c) % 2 == 0` with corner-safe bounce ordering: when moving up-right checks `c == cols - 1` before `r == 0`, and when moving down-left checks `r == rows - 1` before `c == 0`, preventing out-of-bounds stepping at corners.
- **Complexity**: `O(rows * cols)` time and output space (`O(1)` extra working variables).
- **Invariants & Failure Guards**: Null/empty matrices return `new int[0]`.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 129. ValidSudoku

- **Source**: [`ValidSudoku.java`](../../programs/matrices/ValidSudoku.java)
- **Architecture & Responsibility**: Validates partial `9x9` Sudoku boards (`'1'..'9'` and `'.'` wildcards) across rows, columns, and `3x3` boxes.
- **API Contract**:
  - `public static boolean isValid(char[][] board)`
- **Algorithm & Design Trade-offs**: Single pass checks encoded composite keys `"r<r>:<val>"`, `"c<c>:<val>"`, and `"b<r/3>,<c/3>:<val>"` in one `HashSet<String>` rather than allocating 27 separate bitmasks or nested verification loops.
- **Complexity**: `O(1)` bounded work (`81` cells), `O(1)` set entries (`<= 243`).
- **Invariants & Failure Guards**: Rejects `null`, `board.length != 9`, any row null or `length != 9`, and characters outside `{'.', '1'..'9'}` returning `false`.
- **Verification**: Covered in `Batch2Test.testMatrices()`.

### 130. PascalsTriangle

- **Source**: [`PascalsTriangle.java`](../../programs/matrices/PascalsTriangle.java)
- **Architecture & Responsibility**: Generates the first `numRows` rows of Pascal's Triangle.
- **API Contract**:
  - `public static List<List<Integer>> generate(int numRows)`
- **Algorithm & Design Trade-offs**: Derives interior entries `prev.get(c - 1) + prev.get(c)` directly from the prior row with integer additions instead of factorial combinations `nCk` (avoiding factorial overflow cleanly).
- **Complexity**: `O(numRows^2)` time and triangle list space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` for `numRows < 0`; `0` returns empty list.
- **Verification**: Covered in `Batch2Test.testMatrices()` (`generate(4).get(3)` -> `[1, 3, 3, 1]`).
