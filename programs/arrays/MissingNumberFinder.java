package arrays;

/**
 * Finds the single missing number in a sequence containing n distinct values from [0, n] using XOR.
 */
public class MissingNumberFinder {

    /**
     * Returns the missing integer from [0, nums.length] in O(n) time and O(1) space.
     */
    public static int findMissing(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }

    public static void main(String[] args) {
        int[] sample = {3, 0, 1, 4, 2, 6};
        System.out.println("Missing number: " + findMissing(sample));
    }
}
