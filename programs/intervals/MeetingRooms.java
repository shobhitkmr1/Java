package intervals;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Determines meeting attendance feasibility and minimum conference rooms via sweep-line / min-heap.
 */
public class MeetingRooms {

    public static boolean canAttendAll(int[][] meetings) {
        if (meetings == null || meetings.length <= 1) {
            return true;
        }
        int[][] sorted = Arrays.stream(meetings)
                .map(int[]::clone)
                .sorted(Comparator.comparingInt(m -> m[0]))
                .toArray(int[][]::new);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] < sorted[i - 1][1]) {
                return false;
            }
        }
        return true;
    }

    public static int minMeetingRooms(int[][] meetings) {
        if (meetings == null || meetings.length == 0) {
            return 0;
        }
        int[][] sorted = Arrays.stream(meetings)
                .map(int[]::clone)
                .sorted(Comparator.comparingInt(m -> m[0]))
                .toArray(int[][]::new);
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        for (int[] m : sorted) {
            if (!endTimes.isEmpty() && endTimes.peek() <= m[0]) {
                endTimes.poll();
            }
            endTimes.add(m[1]);
        }
        return endTimes.size();
    }

    public static void main(String[] args) {
        int[][] meetings = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("Can attend all: " + canAttendAll(meetings)
                + ", Min rooms: " + minMeetingRooms(meetings));
    }
}
