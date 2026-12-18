package algorithms;

import java.util.Arrays;

/**
 * In-place quicksort using median-style middle pivot selection to mitigate sorted-input worst cases.
 */
public class QuickSort {

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    private static int partition(int[] arr, int low, int high) {
        int mid = low + ((high - low) >>> 1);
        swap(arr, mid, high);
        int pivot = arr[high];
        int storeIdx = low;
        for (int i = low; i < high; i++) {
            if (arr[i] <= pivot) {
                swap(arr, storeIdx++, i);
            }
        }
        swap(arr, storeIdx, high);
        return storeIdx;
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int p = partition(arr, low, high);
        quickSort(arr, low, p - 1);
        quickSort(arr, p + 1, high);
    }

    /**
     * Sorts {@code arr} in ascending order in-place.
     */
    public static int[] sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        if (arr.length > 1) {
            quickSort(arr, 0, arr.length - 1);
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {10, 7, 8, 9, 1, 5};
        System.out.println("Quick sorted: " + Arrays.toString(sort(sample)));
    }
}
