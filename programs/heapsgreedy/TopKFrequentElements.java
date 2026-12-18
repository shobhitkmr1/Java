package heapsgreedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Finds the k most frequent integers in O(n) time via bucket sort by frequency.
 */
public class TopKFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        if (nums == null || k < 0) {
            throw new IllegalArgumentException("Invalid input.");
        }
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : nums) counts.merge(n, 1, Integer::sum);

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) buckets.add(null);
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int freq = entry.getValue();
            if (buckets.get(freq) == null) buckets.set(freq, new ArrayList<>());
            buckets.get(freq).add(entry.getKey());
        }

        int target = Math.min(k, counts.size());
        int[] out = new int[target];
        int idx = 0;
        for (int f = buckets.size() - 1; f >= 0 && idx < target; f--) {
            List<Integer> bucket = buckets.get(f);
            if (bucket != null) {
                for (int val : bucket) {
                    if (idx < target) out[idx++] = val;
                }
            }
        }
        return out;
    }

    public static void main(String[] args) {
        System.out.println("Top 2 frequent: " + Arrays.toString(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
    }
}
