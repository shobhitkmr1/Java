package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Computes the intersection of two sorted disjoint interval lists in O(n + m) time.
 */
public class IntervalIntersection {

    public static int[][] intersect(int[][] first, int[][] second) {
        if (first == null || second == null) {
            return new int[0][0];
        }
        List<int[]> out = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < first.length && j < second.length) {
            int start = Math.max(first[i][0], second[j][0]);
            int end = Math.min(first[i][1], second[j][1]);
            if (start <= end) {
                out.add(new int[]{start, end});
            }
            if (first[i][1] < second[j][1]) i++; else j++;
        }
        return out.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] a = {{0, 2}, {5, 10}, {13, 23}, {24, 25}};
        int[][] b = {{1, 5}, {8, 12}, {15, 24}, {25, 26}};
        System.out.println("Intersections: " + Arrays.deepToString(intersect(a, b)));
    }
}
