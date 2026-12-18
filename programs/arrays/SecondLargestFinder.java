package arrays;

import java.util.OptionalInt;

/**
 * Finds the second-largest distinct element in an array in a single O(n) pass.
 */
public class SecondLargestFinder {

    /**
     * Returns the second-largest distinct value, or empty if fewer than two distinct values exist.
     */
    public static OptionalInt findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return OptionalInt.empty();
        }
        Integer largest = null;
        Integer second = null;
        for (int value : arr) {
            if (largest == null || value > largest) {
                if (largest != null) {
                    second = largest;
                }
                largest = value;
            } else if (value < largest && (second == null || value > second)) {
                second = value;
            }
        }
        return second == null ? OptionalInt.empty() : OptionalInt.of(second);
    }

    public static void main(String[] args) {
        int[] sample = {10, 35, 35, 22, 9};
        System.out.println("Second largest: " + findSecondLargest(sample).orElseThrow());
    }
}
