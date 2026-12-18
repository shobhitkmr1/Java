package dp;

/**
 * Counts unique right/down grid paths while avoiding obstacle cells marked 1.
 */
public class UniquePathsWithObstacles {

    /**
     * Returns number of valid paths from (0,0) to (rows-1, cols-1) avoiding 1 cells.
     */
    public static int countPaths(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int cols = grid[0].length;
        int[] dp = new int[cols];
        dp[0] = grid[0][0] == 0 ? 1 : 0;
        for (int[] row : grid) {
            for (int c = 0; c < cols; c++) {
                if (row[c] == 1) {
                    dp[c] = 0;
                } else if (c > 0) {
                    dp[c] += dp[c - 1];
                }
            }
        }
        return dp[cols - 1];
    }

    public static void main(String[] args) {
        int[][] grid = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        System.out.println("Paths around obstacle: " + countPaths(grid));
    }
}
