package algorithms;

import java.util.Arrays;

/**
 * Stable in-place insertion sort optimal for small or nearly-sorted arrays.
 */
public class InsertionSort {

    /**
     * Sorts {@code arr} in ascending order in-place.
     */
    public static int[] sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {9, 5, 1, 4, 3};
        System.out.println("Insertion sorted: " + Arrays.toString(sort(sample)));
    }
}
