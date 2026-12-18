package dp;

/**
 * Solves the House Robber maximum non-adjacent subarray sum in O(n) time and O(1) space.
 */
public class HouseRobber {

    /**
     * Returns the maximum sum obtainable without selecting two adjacent elements.
     */
    public static int maxRob(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null.");
        }
        int prev2 = 0;
        int prev1 = 0;
        for (int val : values) {
            int take = prev2 + Math.max(0, val);
            int cur = Math.max(prev1, take);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println("Max rob [2,7,9,3,1]: " + maxRob(new int[]{2, 7, 9, 3, 1}));
    }
}
