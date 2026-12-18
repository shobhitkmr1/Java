package bitmanipulation;

import java.util.ArrayList;
import java.util.List;

/**
 * Generates an n-bit binary reflected Gray code sequence where adjacent entries differ by 1 bit.
 */
public class GrayCodeGenerator {

    /**
     * Returns the {@code 2^n} Gray code sequence for {@code n} bits.
     */
    public static List<Integer> generate(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Bit count n must be in [0, 20].");
        }
        int total = 1 << n;
        List<Integer> codes = new ArrayList<>(total);
        for (int i = 0; i < total; i++) {
            codes.add(i ^ (i >> 1));
        }
        return codes;
    }

    public static void main(String[] args) {
        System.out.println("3-bit Gray code: " + generate(3));
    }
}
