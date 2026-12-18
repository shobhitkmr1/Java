package bitmanipulation;

/**
 * Counts set bits (population count) using Brian Kernighan's bit-clearing loop.
 */
public class CountSetBits {

    /**
     * Returns the number of 1-bits in the 32-bit representation of {@code n}.
     */
    public static int countOnes(int n) {
        int count = 0;
        int val = n;
        while (val != 0) {
            val &= (val - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 29;
        System.out.println("Set bits in " + n + " (" + Integer.toBinaryString(n) + "): " + countOnes(n));
    }
}
