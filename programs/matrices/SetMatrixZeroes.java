package matrices;

import java.util.Arrays;

/**
 * Zeroes out entire rows and columns containing a zero using O(1) extra space markers.
 */
public class SetMatrixZeroes {

    public static int[][] setZeroes(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return matrix;
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstColZero = false;

        for (int r = 0; r < rows; r++) {
            if (matrix[r][0] == 0) firstColZero = true;
            for (int c = 1; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }
        for (int r = rows - 1; r >= 0; r--) {
            for (int c = cols - 1; c >= 1; c--) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
            if (firstColZero) {
                matrix[r][0] = 0;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        System.out.println("Zeroed: " + Arrays.deepToString(setZeroes(m)));
    }
}
