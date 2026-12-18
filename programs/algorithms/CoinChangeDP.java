package algorithms;

import java.util.Arrays;

/**
 * Solves the minimum coin change problem using bottom-up dynamic programming.
 */
public class CoinChangeDP {

    /**
     * Returns the minimum number of coins required to make {@code amount}, or -1 if impossible.
     */
    public static int minCoins(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        if (amount == 0) {
            return 0;
        }
        if (coins == null || coins.length == 0) {
            return -1;
        }
        int inf = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin > 0 && coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        System.out.println("Min coins for 11: " + minCoins(coins, 11));
    }
}
