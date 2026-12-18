package algorithms;

/**
 * Computes the maximum sum of any contiguous window of size k using a sliding window in O(n) time.
 */
public class SlidingWindowMaxSum {

    /**
     * Returns the maximum sum of {@code k} consecutive elements in {@code arr}.
     */
    public static int maxWindowSum(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("Window size k must be in [1, arr.length].");
        }
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        int maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] sample = {2, 1, 5, 1, 3, 2};
        System.out.println("Max sum of window k=3: " + maxWindowSum(sample, 3));
    }
}
