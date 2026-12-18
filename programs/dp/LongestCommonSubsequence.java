package dp;

/**
 * Computes Longest Common Subsequence (LCS) length and reconstructs an LCS string.
 */
public class LongestCommonSubsequence {

    /**
     * Returns an LCS string shared by {@code first} and {@code second}.
     */
    public static String findLcs(String first, String second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Input strings cannot be null.");
        }
        int m = first.length();
        int n = second.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (first.charAt(i - 1) == second.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int i = m;
        int j = n;
        while (i > 0 && j > 0) {
            if (first.charAt(i - 1) == second.charAt(j - 1)) {
                sb.append(first.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        String lcs = findLcs("ABCBDAB", "BDCAB");
        System.out.println("LCS: \"" + lcs + "\" (length " + lcs.length() + ")");
    }
}
