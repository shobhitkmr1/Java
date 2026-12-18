package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Solves the Two-Sum problem in O(n) average time using a complement lookup map.
 */
public class TwoSumSolver {

    /**
     * Returns the 0-based indices [i, j] whose values sum to {@code target}, or an empty array if none.
     */
    public static int[] twoSum(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            Integer prevIndex = seen.get(complement);
            if (prevIndex != null) {
                return new int[]{prevIndex, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] sample = {2, 7, 11, 15};
        System.out.println("TwoSum indices for 9: " + Arrays.toString(twoSum(sample, 9)));
    }
}
