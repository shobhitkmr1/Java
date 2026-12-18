package matrices;

/**
 * Searches a row-wise and column-wise ascending matrix in O(m + n) staircase time.
 */
public class SearchSortedMatrix {

    public static boolean contains(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int r = 0;
        int c = matrix[0].length - 1;
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) return true;
            if (matrix[r][c] > target) c--; else r++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] m = {
                {1, 4, 7, 11},
                {2, 5, 8, 12},
                {3, 6, 9, 16}
        };
        System.out.println("Contains 5: " + contains(m, 5) + ", Contains 15: " + contains(m, 15));
    }
}
