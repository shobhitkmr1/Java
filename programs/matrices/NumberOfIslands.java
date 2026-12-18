package matrices;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Counts 4-directionally connected land ('1') islands using iterative BFS (no recursion stack overflow).
 */
public class NumberOfIslands {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static int countIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    islands++;
                    markIsland(grid, visited, r, c);
                }
            }
        }
        return islands;
    }

    private static void markIsland(char[][] grid, boolean[][] visited, int sr, int sc) {
        Deque<int[]> q = new ArrayDeque<>();
        visited[sr][sc] = true;
        q.add(new int[]{sr, sc});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int[] d : DIRS) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];
                if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length
                        && !visited[nr][nc] && grid[nr][nc] == '1') {
                    visited[nr][nc] = true;
                    q.add(new int[]{nr, nc});
                }
            }
        }
    }

    public static void main(String[] args) {
        char[][] grid = {
                {'1', '1', '0', '0'},
                {'1', '0', '0', '1'},
                {'0', '0', '1', '1'}
        };
        System.out.println("Islands count: " + countIslands(grid));
    }
}
