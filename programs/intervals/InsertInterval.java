package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Inserts a new interval into a sorted disjoint interval array and merges overlaps.
 */
public class InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        if (newInterval == null || newInterval.length != 2) {
            throw new IllegalArgumentException("New interval must have length 2.");
        }
        List<int[]> res = new ArrayList<>();
        int i = 0;
        int n = intervals == null ? 0 : intervals.length;
        int start = newInterval[0];
        int end = newInterval[1];

        while (i < n && intervals[i][1] < start) {
            res.add(intervals[i++].clone());
        }
        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        res.add(new int[]{start, end});
        while (i < n) {
            res.add(intervals[i++].clone());
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] existing = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        System.out.println("Inserted [4,8]: " + Arrays.deepToString(insert(existing, new int[]{4, 8})));
    }
}
