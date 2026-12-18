package arrays;

import java.util.Arrays;

/**
 * Provides rectangular matrix addition and transposition with dimension validation.
 */
public class MatrixOperations {

    private static void validateMatrix(int[][] matrix, String label) {
        if (matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException(label + " must be a non-empty rectangular matrix.");
        }
        int cols = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException(label + " has jagged rows.");
            }
        }
    }

    /**
     * Adds two matrices of identical dimensions.
     */
    public static int[][] add(int[][] a, int[][] b) {
        validateMatrix(a, "Matrix A");
        validateMatrix(b, "Matrix B");
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException("Matrix dimensions must match for addition.");
        }
        int rows = a.length;
        int cols = a[0].length;
        int[][] sum = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                sum[r][c] = a[r][c] + b[r][c];
            }
        }
        return sum;
    }

    /**
     * Returns the transpose of {@code matrix}.
     */
    public static int[][] transpose(int[][] matrix) {
        validateMatrix(matrix, "Matrix");
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] out = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                out[c][r] = matrix[r][c];
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Transpose: " + Arrays.deepToString(transpose(a)));
    }
}
