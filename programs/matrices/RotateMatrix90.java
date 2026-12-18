package matrices;

import java.util.Arrays;

/**
 * Rotates an n x n square matrix 90 degrees clockwise in-place (transpose + reverse rows).
 */
public class RotateMatrix90 {

    public static int[][] rotateClockwise(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            throw new IllegalArgumentException("Expected non-empty square matrix.");
        }
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = tmp;
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n / 2; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[r][n - 1 - c];
                matrix[r][n - 1 - c] = tmp;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Rotated 90 CW: " + Arrays.deepToString(rotateClockwise(m)));
    }
}
