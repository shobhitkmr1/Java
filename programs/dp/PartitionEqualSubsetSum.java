package dp;

/**
 * Determines whether a non-negative integer array can be partitioned into two equal-sum subsets.
 */
public class PartitionEqualSubsetSum {

    /**
     * Returns true if {@code nums} can be split into two subsets with identical sum.
     */
    public static boolean canPartition(int[] nums) {
        if (nums == null || nums.length < 2) {
            return false;
        }
        int total = 0;
        for (int num : nums) {
            if (num < 0) {
                throw new IllegalArgumentException("Negative values are unsupported.");
            }
            total += num;
        }
        if ((total & 1) == 1) {
            return false;
        }
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int s = target; s >= num; s--) {
                if (dp[s - num]) {
                    dp[s] = true;
                }
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println("Can partition [1,5,11,5]: " + canPartition(new int[]{1, 5, 11, 5}));
    }
}
