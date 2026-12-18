package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Finds finite common free-time intervals across multiple employee busy schedules.
 */
public class EmployeeFreeTime {

    public static List<int[]> findCommonFreeTime(List<List<int[]>> schedules) {
        List<int[]> allBusy = new ArrayList<>();
        if (schedules != null) {
            for (List<int[]> emp : schedules) {
                if (emp != null) {
                    for (int[] iv : emp) allBusy.add(iv.clone());
                }
            }
        }
        if (allBusy.size() <= 1) {
            return List.of();
        }
        allBusy.sort(Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));

        List<int[]> free = new ArrayList<>();
        int maxEnd = allBusy.get(0)[1];
        for (int i = 1; i < allBusy.size(); i++) {
            int[] cur = allBusy.get(i);
            if (cur[0] > maxEnd) {
                free.add(new int[]{maxEnd, cur[0]});
            }
            maxEnd = Math.max(maxEnd, cur[1]);
        }
        return free;
    }

    public static void main(String[] args) {
        List<List<int[]>> schedules = List.of(
                List.of(new int[]{1, 2}, new int[]{5, 6}),
                List.of(new int[]{1, 3}),
                List.of(new int[]{4, 10})
        );
        System.out.println("Free intervals: " + Arrays.deepToString(findCommonFreeTime(schedules).toArray()));
    }
}
