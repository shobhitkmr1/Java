package dp;

/**
 * Computes minimum Levenshtein Edit Distance (insert, delete, replace) via 2D DP.
 */
public class EditDistance {

    /**
     * Returns minimum single-character edits to transform {@code source} into {@code target}.
     */
    public static int minDistance(String source, String target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Strings cannot be null.");
        }
        int m = source.length();
        int n = target.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (source.charAt(i - 1) == target.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println("Edit distance(\"horse\", \"ros\"): " + minDistance("horse", "ros"));
    }
}
