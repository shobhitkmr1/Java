package recursion;

import java.util.Arrays;

/**
 * Counts unique right/down paths in an m x n grid using memoized top-down recursion.
 */
public class GridUniquePaths {

    /**
     * Returns the number of distinct paths from top-left to bottom-right.
     */
    public static long countPaths(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be positive.");
        }
        long[][] memo = new long[rows][cols];
        for (long[] row : memo) {
            Arrays.fill(row, -1L);
        }
        return dfs(0, 0, rows, cols, memo);
    }

    private static long dfs(int r, int c, int rows, int cols, long[][] memo) {
        if (r == rows - 1 && c == cols - 1) {
            return 1L;
        }
        if (r >= rows || c >= cols) {
            return 0L;
        }
        if (memo[r][c] != -1L) {
            return memo[r][c];
        }
        memo[r][c] = dfs(r + 1, c, rows, cols, memo) + dfs(r, c + 1, rows, cols, memo);
        return memo[r][c];
    }

    public static void main(String[] args) {
        System.out.println("Unique paths in 3x7 grid: " + countPaths(3, 7));
    }
}
