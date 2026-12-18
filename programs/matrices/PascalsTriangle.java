package matrices;

import java.util.ArrayList;
import java.util.List;

/**
 * Generates Pascal's Triangle rows up to numRows.
 */
public class PascalsTriangle {

    public static List<List<Integer>> generate(int numRows) {
        if (numRows < 0) {
            throw new IllegalArgumentException("Row count cannot be negative.");
        }
        List<List<Integer>> triangle = new ArrayList<>(numRows);
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>(r + 1);
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    row.add(1);
                } else {
                    List<Integer> prev = triangle.get(r - 1);
                    row.add(prev.get(c - 1) + prev.get(c));
                }
            }
            triangle.add(row);
        }
        return triangle;
    }

    public static void main(String[] args) {
        System.out.println("Pascal(5): " + generate(5));
    }
}
