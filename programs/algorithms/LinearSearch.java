package algorithms;

/**
 * Performs sequential linear search returning the first matching index or -1.
 */
public class LinearSearch {

    /**
     * Searches {@code arr} for {@code target} in O(n) time.
     */
    public static int search(int[] arr, int target) {
        if (arr == null) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sample = {15, 42, 7, 23, 9};
        System.out.println("Index of 23: " + search(sample, 23));
    }
}
