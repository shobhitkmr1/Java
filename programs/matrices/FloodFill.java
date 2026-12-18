package matrices;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Performs 4-directional iterative BFS flood fill starting from (sr, sc).
 */
public class FloodFill {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static int[][] fill(int[][] image, int sr, int sc, int newColor) {
        if (image == null || image.length == 0 || image[0].length == 0) {
            return image;
        }
        int original = image[sr][sc];
        if (original == newColor) {
            return image;
        }
        Deque<int[]> queue = new ArrayDeque<>();
        image[sr][sc] = newColor;
        queue.add(new int[]{sr, sc});

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int[] d : DIRS) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];
                if (nr >= 0 && nc >= 0 && nr < image.length && nc < image[0].length
                        && image[nr][nc] == original) {
                    image[nr][nc] = newColor;
                    queue.add(new int[]{nr, nc});
                }
            }
        }
        return image;
    }

    public static void main(String[] args) {
        int[][] img = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        System.out.println("Flood filled: " + Arrays.deepToString(fill(img, 1, 1, 2)));
    }
}
