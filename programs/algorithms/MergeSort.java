package algorithms;

import java.util.Arrays;

/**
 * Stable divide-and-conquer merge sort running in guaranteed O(n log n) time.
 */
public class MergeSort {

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        System.arraycopy(arr, left, temp, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            arr[k++] = (temp[i] <= temp[j]) ? temp[i++] : temp[j++];
        }
        while (i <= mid) {
            arr[k++] = temp[i++];
        }
    }

    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + ((right - left) >>> 1);
        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    /**
     * Sorts {@code arr} in ascending order in-place.
     */
    public static int[] sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        if (arr.length > 1) {
            mergeSort(arr, new int[arr.length], 0, arr.length - 1);
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sample = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Merge sorted: " + Arrays.toString(sort(sample)));
    }
}
