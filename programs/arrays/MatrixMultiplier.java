package arrays;

import java.util.Arrays;

/**
 * Performs dense matrix multiplication with row/column dimension validation.
 */
public class MatrixMultiplier {

    /**
     * Multiplies an (m x k) matrix {@code a} by a (k x n) matrix {@code b}.
     */
    public static int[][] multiply(int[][] a, int[][] b) {
        if (a == null || b == null || a.length == 0 || b.length == 0 || a[0].length == 0 || b[0].length == 0) {
            throw new IllegalArgumentException("Matrices must be non-empty.");
        }
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        if (colsA != b.length) {
            throw new IllegalArgumentException("Incompatible dimensions: A columns (" + colsA + ") != B rows (" + b.length + ").");
        }
        int[][] product = new int[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int k = 0; k < colsA; k++) {
                int aik = a[i][k];
                for (int j = 0; j < colsB; j++) {
                    product[i][j] += aik * b[k][j];
                }
            }
        }
        return product;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        System.out.println("Product: " + Arrays.deepToString(multiply(a, b)));
    }
}
