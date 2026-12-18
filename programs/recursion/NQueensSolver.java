package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Solves the N-Queens placement problem using backtracking with O(1) conflict lookups.
 */
public class NQueensSolver {

    /**
     * Returns all valid N-Queens board configurations as lists of strings ('Q' and '.').
     */
    public static List<List<String>> solveNQueens(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Board size n must be positive.");
        }
        List<List<String>> solutions = new ArrayList<>();
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n];
        boolean[] diag2 = new boolean[2 * n];
        int[] queenCols = new int[n];
        place(0, n, cols, diag1, diag2, queenCols, solutions);
        return solutions;
    }

    private static void place(int row, int n, boolean[] cols, boolean[] diag1, boolean[] diag2,
                              int[] queenCols, List<List<String>> solutions) {
        if (row == n) {
            List<String> board = new ArrayList<>(n);
            for (int r = 0; r < n; r++) {
                char[] chars = new char[n];
                Arrays.fill(chars, '.');
                chars[queenCols[r]] = 'Q';
                board.add(new String(chars));
            }
            solutions.add(board);
            return;
        }
        for (int c = 0; c < n; c++) {
            int d1 = row - c + n;
            int d2 = row + c;
            if (cols[c] || diag1[d1] || diag2[d2]) continue;
            cols[c] = diag1[d1] = diag2[d2] = true;
            queenCols[row] = c;
            place(row + 1, n, cols, diag1, diag2, queenCols, solutions);
            cols[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 4;
        System.out.println(n + "-Queens solutions: " + solveNQueens(n).size());
    }
}
