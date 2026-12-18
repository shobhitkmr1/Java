package dp;

/**
 * Solves the Rod Cutting unbounded optimization problem via bottom-up DP.
 */
public class RodCutting {

    /**
     * Returns maximum revenue obtainable from cutting a rod of length {@code prices.length}.
     * {@code prices[i]} is the price of a piece of length {@code i + 1}.
     */
    public static int maxRevenue(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }
        int n = prices.length;
        int[] dp = new int[n + 1];
        for (int len = 1; len <= n; len++) {
            int best = Integer.MIN_VALUE;
            for (int cut = 1; cut <= len; cut++) {
                best = Math.max(best, prices[cut - 1] + dp[len - cut]);
            }
            dp[len] = best;
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int[] prices = {1, 5, 8, 9, 10, 17, 17, 20};
        System.out.println("Max rod revenue: " + maxRevenue(prices));
    }
}
