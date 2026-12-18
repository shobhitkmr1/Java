package collectionsutils;

/**
 * Finds the median of two sorted integer arrays in O(log(min(m, n))) time via binary partition.
 */
public class MedianOfTwoSortedArrays {

    public static double findMedian(int[] a, int[] b) {
        if ((a == null || a.length == 0) && (b == null || b.length == 0)) {
            throw new IllegalArgumentException("At least one array must be non-empty.");
        }
        int[] first = a == null ? new int[0] : a;
        int[] second = b == null ? new int[0] : b;
        if (first.length > second.length) {
            return findMedian(second, first);
        }

        int m = first.length;
        int n = second.length;
        int low = 0;
        int high = m;
        int halfLen = (m + n + 1) / 2;

        while (low <= high) {
            int i = low + ((high - low) >>> 1);
            int j = halfLen - i;

            int leftA = (i == 0) ? Integer.MIN_VALUE : first[i - 1];
            int rightA = (i == m) ? Integer.MAX_VALUE : first[i];
            int leftB = (j == 0) ? Integer.MIN_VALUE : second[j - 1];
            int rightB = (j == n) ? Integer.MAX_VALUE : second[j];

            if (leftA <= rightB && leftB <= rightA) {
                if (((m + n) & 1) == 1) {
                    return Math.max(leftA, leftB);
                }
                return (Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;
            }
            if (leftA > rightB) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays must be sorted ascending.");
    }

    public static void main(String[] args) {
        System.out.println("Median([1,3], [2]): " + findMedian(new int[]{1, 3}, new int[]{2}));
        System.out.println("Median([1,2], [3,4]): " + findMedian(new int[]{1, 2}, new int[]{3, 4}));
    }
}
