package collectionsutils;

import java.util.HashMap;
import java.util.Map;

/**
 * Counts contiguous subarrays whose elements sum to k in O(n) using prefix-sum frequency hashing.
 */
public class SubarraySumEqualsK {

    public static int countSubarrays(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0, 1);

        int runningSum = 0;
        int totalMatches = 0;
        for (int num : nums) {
            runningSum += num;
            totalMatches += prefixCounts.getOrDefault(runningSum - k, 0);
            prefixCounts.merge(runningSum, 1, Integer::sum);
        }
        return totalMatches;
    }

    public static void main(String[] args) {
        System.out.println("Subarrays summing to 3 in [1,2,3]: "
                + countSubarrays(new int[]{1, 2, 3}, 3));
    }
}
