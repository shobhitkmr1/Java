package algorithms;

import java.util.Arrays;

/**
 * Stable bubble sort with early-exit optimization when a pass makes no swaps.
 */
public class BubbleSort {

    /**
     * Sorts {@code arr} in ascending order in-place.
     */
    public static int[] sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        for (int pass = 0; pass < arr.length - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < arr.length - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    int tmp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Bubble sorted: " + Arrays.toString(sort(sample)));
    }
}
