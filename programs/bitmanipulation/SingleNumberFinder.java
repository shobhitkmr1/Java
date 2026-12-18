package bitmanipulation;

import java.util.Arrays;

/**
 * Finds the unique element where every other element appears twice using XOR.
 */
public class SingleNumberFinder {

    /**
     * Returns the single non-duplicated integer in {@code nums}.
     */
    public static int findSingle(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array must be non-empty.");
        }
        int xor = 0;
        for (int n : nums) {
            xor ^= n;
        }
        return xor;
    }

    /**
     * Finds the two unique numbers when every other element appears twice.
     */
    public static int[] findTwoSingles(int[] nums) {
        int xorAll = 0;
        for (int n : nums) xorAll ^= n;
        int diffBit = xorAll & -xorAll;
        int a = 0;
        int b = 0;
        for (int n : nums) {
            if ((n & diffBit) == 0) a ^= n;
            else b ^= n;
        }
        return new int[]{Math.min(a, b), Math.max(a, b)};
    }

    public static void main(String[] args) {
        System.out.println("Single in [4,1,2,1,2]: " + findSingle(new int[]{4, 1, 2, 1, 2}));
        System.out.println("Two singles in [1,2,1,3,2,5]: " + Arrays.toString(findTwoSingles(new int[]{1, 2, 1, 3, 2, 5})));
    }
}
