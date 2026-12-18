package arrays;

import java.util.Arrays;

/**
 * Removes duplicates from a sorted array and returns the deduplicated prefix copy.
 */
public class RemoveDuplicatesSorted {

    /**
     * Returns a new array containing the unique elements from sorted {@code sorted}.
     */
    public static int[] deduplicate(int[] sorted) {
        if (sorted == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        if (sorted.length == 0) {
            return new int[0];
        }
        int[] work = Arrays.copyOf(sorted, sorted.length);
        int writeIdx = 1;
        for (int readIdx = 1; readIdx < work.length; readIdx++) {
            if (work[readIdx] != work[writeIdx - 1]) {
                work[writeIdx++] = work[readIdx];
            }
        }
        return Arrays.copyOf(work, writeIdx);
    }

    public static void main(String[] args) {
        int[] sorted = {1, 1, 2, 2, 3, 4, 4, 5};
        System.out.println("Unique: " + Arrays.toString(deduplicate(sorted)));
    }
}
