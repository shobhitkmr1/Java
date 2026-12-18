package algorithms;

/**
 * Overflow-safe iterative binary search on ascending sorted arrays in O(log n) time.
 */
public class BinarySearch {

    /**
     * Returns an index of {@code target} in sorted {@code sorted}, or -1 if absent.
     */
    public static int search(int[] sorted, int target) {
        if (sorted == null || sorted.length == 0) {
            return -1;
        }
        int left = 0;
        int right = sorted.length - 1;
        while (left <= right) {
            int mid = left + ((right - left) >>> 1);
            if (sorted[mid] == target) {
                return mid;
            }
            if (sorted[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sorted = {-10, -3, 0, 5, 9, 12, 18};
        System.out.println("Index of 9: " + search(sorted, 9));
    }
}
