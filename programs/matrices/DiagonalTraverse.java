package matrices;

import java.util.Arrays;

/**
 * Traverses an m x n matrix in alternating upward/downward diagonal zigzag order.
 */
public class DiagonalTraverse {

    public static int[] findDiagonalOrder(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return new int[0];
        }
        int rows = mat.length;
        int cols = mat[0].length;
        int[] out = new int[rows * cols];
        int r = 0;
        int c = 0;

        for (int i = 0; i < out.length; i++) {
            out[i] = mat[r][c];
            if ((r + c) % 2 == 0) {
                if (c == cols - 1) r++;
                else if (r == 0) c++;
                else { r--; c++; }
            } else {
                if (r == rows - 1) c++;
                else if (c == 0) r++;
                else { r++; c--; }
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Diagonal zigzag: " + Arrays.toString(findDiagonalOrder(m)));
    }
}
