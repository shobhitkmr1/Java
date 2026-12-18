package bitmanipulation;

/**
 * Computes the bitwise AND of all integers in the inclusive range [left, right].
 */
public class BitwiseRangeAnd {

    /**
     * Finds the common binary prefix of {@code left} and {@code right} in O(1) shifts.
     */
    public static int rangeBitwiseAnd(int left, int right) {
        if (left < 0 || right < left) {
            throw new IllegalArgumentException("Expected 0 <= left <= right.");
        }
        int shifts = 0;
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shifts++;
        }
        return left << shifts;
    }

    public static void main(String[] args) {
        System.out.println("Range AND [5, 7]: " + rangeBitwiseAnd(5, 7));
    }
}
