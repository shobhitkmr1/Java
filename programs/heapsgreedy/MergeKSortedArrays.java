package heapsgreedy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Merges k sorted integer arrays in O(N log k) time using a min-heap.
 */
public class MergeKSortedArrays {

    private record Entry(int value, int arrayIdx, int elemIdx) {}

    public static int[] merge(int[][] sortedArrays) {
        if (sortedArrays == null || sortedArrays.length == 0) {
            return new int[0];
        }
        int totalLength = 0;
        PriorityQueue<Entry> minHeap = new PriorityQueue<>(Comparator.comparingInt(Entry::value));
        for (int i = 0; i < sortedArrays.length; i++) {
            int[] arr = sortedArrays[i];
            if (arr != null && arr.length > 0) {
                totalLength += arr.length;
                minHeap.offer(new Entry(arr[0], i, 0));
            }
        }

        int[] merged = new int[totalLength];
        int outIdx = 0;
        while (!minHeap.isEmpty()) {
            Entry cur = minHeap.poll();
            merged[outIdx++] = cur.value;
            int nextIdx = cur.elemIdx + 1;
            int[] source = sortedArrays[cur.arrayIdx];
            if (nextIdx < source.length) {
                minHeap.offer(new Entry(source[nextIdx], cur.arrayIdx, nextIdx));
            }
        }
        return merged;
    }

    public static void main(String[] args) {
        int[][] arrays = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        System.out.println("Merged k arrays: " + Arrays.toString(merge(arrays)));
    }
}
