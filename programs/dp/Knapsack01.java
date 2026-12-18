package dp;

/**
 * Solves the 0/1 Knapsack optimization problem using 1D dynamic programming.
 */
public class Knapsack01 {

    /**
     * Returns the maximum total value fitting within {@code capacity}.
     */
    public static int maxValue(int[] weights, int[] values, int capacity) {
        if (weights == null || values == null || weights.length != values.length || capacity < 0) {
            throw new IllegalArgumentException("Weights and values must have equal length and non-negative capacity.");
        }
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            int w = weights[i];
            int v = values[i];
            if (w < 0) {
                throw new IllegalArgumentException("Item weights cannot be negative.");
            }
            for (int cap = capacity; cap >= w; cap--) {
                dp[cap] = Math.max(dp[cap], dp[cap - w] + v);
            }
        }
        return dp[capacity];
    }

    public static void main(String[] args) {
        int[] w = {1, 3, 4, 5};
        int[] v = {1, 4, 5, 7};
        System.out.println("0/1 Knapsack max value (cap=7): " + maxValue(w, v, 7));
    }
}
