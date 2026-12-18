package recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Generates the power set (all 2^n subsets) of an integer array via backtracking.
 */
public class SubsetGenerator {

    /**
     * Returns all subsets of {@code nums}.
     */
    public static List<List<Integer>> generateSubsets(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int index, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = index; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] sample = {1, 2, 3};
        System.out.println("Subsets: " + generateSubsets(sample));
    }
}
