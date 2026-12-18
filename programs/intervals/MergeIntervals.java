package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Merges overlapping [start, end] intervals in O(n log n) time.
 */
public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return intervals == null ? new int[0][0] : intervals;
        }
        int[][] sorted = Arrays.stream(intervals)
                .map(int[]::clone)
                .sorted(Comparator.comparingInt((int[] iv) -> iv[0]).thenComparingInt(iv -> iv[1]))
                .toArray(int[][]::new);

        List<int[]> merged = new ArrayList<>();
        int[] current = sorted[0];
        merged.add(current);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                current = sorted[i];
                merged.add(current);
            }
        }
        return merged.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] sample = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println("Merged: " + Arrays.deepToString(merge(sample)));
    }
}
