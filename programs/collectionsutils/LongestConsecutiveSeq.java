package collectionsutils;

import java.util.HashSet;
import java.util.Set;

/**
 * Computes the longest consecutive integer sequence length in O(n) time using a HashSet.
 */
public class LongestConsecutiveSeq {

    public static int longestStreak(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);

        int best = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {
                int cur = n;
                int streak = 1;
                while (set.contains(cur + 1)) {
                    cur++;
                    streak++;
                }
                best = Math.max(best, streak);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println("Longest streak [100,4,200,1,3,2]: "
                + longestStreak(new int[]{100, 4, 200, 1, 3, 2}));
    }
}
