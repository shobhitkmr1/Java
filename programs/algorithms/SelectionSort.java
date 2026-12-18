package algorithms;

import java.util.Arrays;

/**
 * In-place selection sort minimizing total write swaps to O(n).
 */
public class SelectionSort {

    /**
     * Sorts {@code arr} in ascending order in-place.
     */
    public static int[] sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int tmp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = tmp;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {29, 10, 14, 37, 13};
        System.out.println("Selection sorted: " + Arrays.toString(sort(sample)));
    }
}
