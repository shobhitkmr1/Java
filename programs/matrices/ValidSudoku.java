package matrices;

import java.util.HashSet;
import java.util.Set;

/**
 * Validates a 9x9 Sudoku board across rows, columns, and 3x3 sub-boxes in a single pass.
 */
public class ValidSudoku {

    public static boolean isValid(char[][] board) {
        if (board == null || board.length != 9) {
            return false;
        }
        Set<String> seen = new HashSet<>();
        for (int r = 0; r < 9; r++) {
            if (board[r] == null || board[r].length != 9) return false;
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];
                if (val == '.') continue;
                if (val < '1' || val > '9') return false;
                if (!seen.add("r" + r + ":" + val)
                        || !seen.add("c" + c + ":" + val)
                        || !seen.add("b" + (r / 3) + "," + (c / 3) + ":" + val)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        System.out.println("Valid Sudoku: " + isValid(board));
    }
}
