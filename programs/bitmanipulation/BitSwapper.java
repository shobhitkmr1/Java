package bitmanipulation;

/**
 * Swaps even and odd bit positions in a 32-bit integer in O(1) operations.
 */
public class BitSwapper {

    private static final int EVEN_MASK = 0xAAAAAAAA;
    private static final int ODD_MASK = 0x55555555;

    /**
     * Swaps every adjacent pair of bits (0<->1, 2<->3, ..., 30<->31).
     */
    public static int swapEvenOddBits(int n) {
        return ((n & EVEN_MASK) >>> 1) | ((n & ODD_MASK) << 1);
    }

    public static void main(String[] args) {
        int n = 23; // 0001_0111 -> 0010_1011 (43)
        System.out.println(n + " swapped -> " + swapEvenOddBits(n));
    }
}
