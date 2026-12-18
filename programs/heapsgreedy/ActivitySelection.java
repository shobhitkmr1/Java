package heapsgreedy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Selects the maximum set of non-overlapping activities using earliest-finish-time greedy ordering.
 */
public class ActivitySelection {

    public record Activity(String name, int start, int end) {}

    public static List<Activity> selectMaxActivities(List<Activity> activities) {
        if (activities == null || activities.isEmpty()) {
            return List.of();
        }
        List<Activity> sorted = new ArrayList<>(activities);
        sorted.sort(Comparator.comparingInt(Activity::end).thenComparingInt(Activity::start));

        List<Activity> chosen = new ArrayList<>();
        int lastEnd = Integer.MIN_VALUE;
        for (Activity act : sorted) {
            if (act.start >= lastEnd) {
                chosen.add(act);
                lastEnd = act.end;
            }
        }
        return chosen;
    }

    public static void main(String[] args) {
        List<Activity> list = List.of(
                new Activity("A", 1, 4),
                new Activity("B", 3, 5),
                new Activity("C", 0, 6),
                new Activity("D", 5, 7),
                new Activity("E", 8, 9)
        );
        System.out.println("Selected: " + selectMaxActivities(list));
    }
}
