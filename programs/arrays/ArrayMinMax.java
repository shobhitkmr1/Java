package arrays;

import java.util.Arrays;

/**
 * Finds the minimum and maximum values of a non-empty int array in a single O(n) pass.
 */
public class ArrayMinMax {

    public record MinMax(int min, int max) {}

    /**
     * Returns the minimum and maximum elements in {@code values}.
     */
    public static MinMax findMinMax(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element.");
        }
        int min = values[0];
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] < min) min = values[i];
            if (values[i] > max) max = values[i];
        }
        return new MinMax(min, max);
    }

    public static void main(String[] args) {
        int[] sample = {12, -4, 57, 0, 19, 88, -15};
        System.out.println("Array: " + Arrays.toString(sample) + " -> " + findMinMax(sample));
    }
}
