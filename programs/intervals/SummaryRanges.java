package intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * Summarizes sorted unique integers into compact contiguous range strings ("a->b").
 */
public class SummaryRanges {

    public static List<String> summarize(int[] sortedUnique) {
        List<String> ranges = new ArrayList<>();
        if (sortedUnique == null || sortedUnique.length == 0) {
            return ranges;
        }
        int start = sortedUnique[0];
        for (int i = 0; i < sortedUnique.length; i++) {
            boolean isEnd = (i == sortedUnique.length - 1) || (sortedUnique[i] + 1 != sortedUnique[i + 1]);
            if (isEnd) {
                ranges.add(start == sortedUnique[i]
                        ? String.valueOf(start)
                        : start + "->" + sortedUnique[i]);
                if (i + 1 < sortedUnique.length) {
                    start = sortedUnique[i + 1];
                }
            }
        }
        return ranges;
    }

    public static void main(String[] args) {
        System.out.println("Ranges: " + summarize(new int[]{0, 1, 2, 4, 5, 7}));
    }
}
