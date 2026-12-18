package bitmanipulation;

import java.util.Arrays;

/**
 * Finds the missing and duplicate numbers in an array of 1..n using XOR partitioning.
 */
public class MissingAndRepeating {

    /**
     * Returns {@code [missing, repeating]} for an array of size n containing values in [1, n].
     */
    public static int[] find(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array must be non-empty.");
        }
        int n = nums.length;
        int xor = 0;
        for (int i = 0; i < n; i++) {
            xor ^= nums[i] ^ (i + 1);
        }
        int setBit = xor & -xor;
        int bucket0 = 0;
        int bucket1 = 0;
        for (int i = 0; i < n; i++) {
            if ((nums[i] & setBit) != 0) bucket1 ^= nums[i]; else bucket0 ^= nums[i];
            int expected = i + 1;
            if ((expected & setBit) != 0) bucket1 ^= expected; else bucket0 ^= expected;
        }
        for (int num : nums) {
            if (num == bucket0) {
                return new int[]{bucket1, bucket0};
            }
        }
        return new int[]{bucket0, bucket1};
    }

    public static void main(String[] args) {
        System.out.println("[missing, repeating] in [3,1,2,5,3]: "
                + Arrays.toString(find(new int[]{3, 1, 2, 5, 3})));
    }
}
