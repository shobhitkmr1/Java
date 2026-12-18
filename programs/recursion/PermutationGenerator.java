package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Generates all unique permutations of an array (including inputs with duplicate elements).
 */
public class PermutationGenerator {

    /**
     * Returns all distinct permutations of {@code nums} in lexicographical order.
     */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[sorted.length];
        backtrack(sorted, used, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] sorted, boolean[] used, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == sorted.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < sorted.length; i++) {
            if (used[i]) continue;
            if (i > 0 && sorted[i] == sorted[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            current.add(sorted[i]);
            backtrack(sorted, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println("Unique permutations of [1,1,2]: " + permuteUnique(new int[]{1, 1, 2}));
    }
}
