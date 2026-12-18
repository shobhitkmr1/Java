package arrays;

import java.util.Arrays;

/**
 * Rotates an array in-place using the three-step reversal algorithm in O(n) time and O(1) space.
 */
public class ArrayRotator {

    private static void reverseSlice(int[] arr, int left, int right) {
        while (left < right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
    }

    /**
     * Rotates {@code arr} to the right by {@code steps} positions in-place.
     */
    public static int[] rotateRight(int[] arr, int steps) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        if (arr.length <= 1) {
            return arr;
        }
        int k = Math.floorMod(steps, arr.length);
        if (k == 0) {
            return arr;
        }
        reverseSlice(arr, 0, arr.length - 1);
        reverseSlice(arr, 0, k - 1);
        reverseSlice(arr, k, arr.length - 1);
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("Rotated right by 3: " + Arrays.toString(rotateRight(sample, 3)));
    }
}
