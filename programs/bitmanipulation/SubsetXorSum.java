package bitmanipulation;

/**
 * Computes the sum of XOR totals across all 2^n subsets in O(n) time.
 */
public class SubsetXorSum {

    /**
     * Uses the bitwise OR property: every bit set in at least one element contributes to 2^(n-1) subsets.
     */
    public static int sumAllSubsetXors(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int orAll = 0;
        for (int n : nums) {
            orAll |= n;
        }
        return orAll << (nums.length - 1);
    }

    public static void main(String[] args) {
        System.out.println("Subset XOR sum [5,1,6]: " + sumAllSubsetXors(new int[]{5, 1, 6}));
    }
}
