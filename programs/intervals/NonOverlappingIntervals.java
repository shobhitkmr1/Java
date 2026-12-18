package intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Computes minimum interval removals needed so remaining intervals are non-overlapping.
 */
public class NonOverlappingIntervals {

    public static int minRemovals(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return 0;
        }
        int[][] sorted = Arrays.stream(intervals)
                .map(int[]::clone)
                .sorted(Comparator.comparingInt(iv -> iv[1]))
                .toArray(int[][]::new);

        int kept = 1;
        int lastEnd = sorted[0][1];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] >= lastEnd) {
                kept++;
                lastEnd = sorted[i][1];
            }
        }
        return sorted.length - kept;
    }

    public static void main(String[] args) {
        int[][] sample = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        System.out.println("Min removals: " + minRemovals(sample));
    }
}
