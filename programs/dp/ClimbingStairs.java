package dp;

/**
 * Counts distinct ways to climb n stairs taking 1 or 2 steps at a time in O(n) time and O(1) space.
 */
public class ClimbingStairs {

    /**
     * Returns the number of distinct ways to reach step {@code n}.
     */
    public static long countWays(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Stair count cannot be negative.");
        }
        if (n <= 1) {
            return 1L;
        }
        long prev2 = 1L;
        long prev1 = 1L;
        for (int i = 2; i <= n; i++) {
            long cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 6;
        System.out.println("Ways to climb " + n + " stairs: " + countWays(n));
    }
}
