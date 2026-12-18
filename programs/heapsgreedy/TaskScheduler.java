package heapsgreedy;

/**
 * Computes minimum CPU intervals needed to schedule tasks with identical cooldown n.
 */
public class TaskScheduler {

    public static int leastIntervals(char[] tasks, int cooldown) {
        if (tasks == null || tasks.length == 0) {
            return 0;
        }
        if (cooldown < 0) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        int[] freq = new int[26];
        int maxFreq = 0;
        for (char t : tasks) {
            int count = ++freq[t - 'A'];
            maxFreq = Math.max(maxFreq, count);
        }
        int maxCount = 0;
        for (int f : freq) {
            if (f == maxFreq) maxCount++;
        }
        int frameSlots = (maxFreq - 1) * (cooldown + 1) + maxCount;
        return Math.max(tasks.length, frameSlots);
    }

    public static void main(String[] args) {
        System.out.println("Min intervals for AAABBB cooldown=2: "
                + leastIntervals(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2));
    }
}
