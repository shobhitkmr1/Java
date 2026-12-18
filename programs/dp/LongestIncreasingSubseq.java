package dp;

/**
 * Computes Longest Increasing Subsequence (LIS) length in O(n log n) using patience tails.
 */
public class LongestIncreasingSubseq {

    /**
     * Returns the length of the longest strictly increasing subsequence in {@code nums}.
     */
    public static int lengthOfLIS(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int left = 0;
            int right = size;
            while (left < right) {
                int mid = left + ((right - left) >>> 1);
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            tails[left] = num;
            if (left == size) {
                size++;
            }
        }
        return size;
    }

    public static void main(String[] args) {
        int[] sample = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("LIS length: " + lengthOfLIS(sample));
    }
}
