package bitmanipulation;

/**
 * Reverses the 32 bits of an integer in O(1) using divide-and-conquer bit masking.
 */
public class ReverseBits {

    /**
     * Reverses all 32 bit positions of {@code n}.
     */
    public static int reverse32(int n) {
        int val = n;
        val = ((val & 0xFFFF0000) >>> 16) | ((val & 0x0000FFFF) << 16);
        val = ((val & 0xFF00FF00) >>> 8) | ((val & 0x00FF00FF) << 8);
        val = ((val & 0xF0F0F0F0) >>> 4) | ((val & 0x0F0F0F0F) << 4);
        val = ((val & 0xCCCCCCCC) >>> 2) | ((val & 0x33333333) << 2);
        val = ((val & 0xAAAAAAAA) >>> 1) | ((val & 0x55555555) << 1);
        return val;
    }

    public static void main(String[] args) {
        int n = 43261596;
        System.out.println(n + " reversed -> " + reverse32(n));
    }
}
