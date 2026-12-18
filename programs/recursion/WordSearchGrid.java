package recursion;

/**
 * Searches a 2D character grid for a target word using 4-directional DFS backtracking.
 */
public class WordSearchGrid {

    /**
     * Returns true if {@code word} can be formed by sequentially adjacent non-reused cells.
     */
    public static boolean exists(char[][] board, String word) {
        if (board == null || board.length == 0 || word == null || word.isEmpty()) {
            return false;
        }
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(board, word, 0, r, c, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(char[][] board, String word, int idx, int r, int c, boolean[][] visited) {
        if (idx == word.length()) {
            return true;
        }
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length
                || visited[r][c] || board[r][c] != word.charAt(idx)) {
            return false;
        }
        visited[r][c] = true;
        boolean found = dfs(board, word, idx + 1, r + 1, c, visited)
                || dfs(board, word, idx + 1, r - 1, c, visited)
                || dfs(board, word, idx + 1, r, c + 1, visited)
                || dfs(board, word, idx + 1, r, c - 1, visited);
        visited[r][c] = false;
        return found;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        System.out.println("Word \"ABCCED\" exists: " + exists(board, "ABCCED"));
    }
}
