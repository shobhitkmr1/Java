package intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Finds the minimum number of vertical arrows required to burst all horizontal balloon intervals.
 */
public class MinimumArrowsBalloons {

    public static int findMinArrows(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }
        int[][] sorted = Arrays.stream(points)
                .map(int[]::clone)
                .sorted(Comparator.comparingInt(p -> p[1]))
                .toArray(int[][]::new);

        int arrows = 1;
        int arrowX = sorted[0][1];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] > arrowX) {
                arrows++;
                arrowX = sorted[i][1];
            }
        }
        return arrows;
    }

    public static void main(String[] args) {
        int[][] balloons = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        System.out.println("Min arrows: " + findMinArrows(balloons));
    }
}
