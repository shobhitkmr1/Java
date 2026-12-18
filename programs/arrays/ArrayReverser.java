package arrays;

import java.util.Arrays;

/**
 * Reverses an integer array in-place using O(1) extra space.
 */
public class ArrayReverser {

    /**
     * Reverses {@code arr} in-place and returns the same array reference.
     */
    public static int[] reverse(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {1, 2, 3, 4, 5};
        System.out.println("Reversed: " + Arrays.toString(reverse(sample)));
    }
}
