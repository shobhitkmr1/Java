package dp;

/**
 * Computes minimum scalar multiplications needed to multiply a chain of matrices via interval DP.
 */
public class MatrixChainOrder {

    /**
     * Given dimension array {@code dims} of length n+1 where matrix i has shape dims[i-1] x dims[i],
     * returns minimum scalar multiplications.
     */
    public static int minMultiplications(int[] dims) {
        if (dims == null || dims.length < 2) {
            throw new IllegalArgumentException("At least two dimensions required.");
        }
        int n = dims.length - 1;
        int[][] dp = new int[n][n];
        for (int chainLen = 2; chainLen <= n; chainLen++) {
            for (int i = 0; i <= n - chainLen; i++) {
                int j = i + chainLen - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + dims[i] * dims[k + 1] * dims[j + 1];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println("Min multiplications [40,20,30,10,30]: "
                + minMultiplications(new int[]{40, 20, 30, 10, 30}));
    }
}
