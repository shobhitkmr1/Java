package intervals;

/**
 * Simulates vehicle passenger capacity across trips [passengers, from, to] using a difference array.
 */
public class CarPoolingCheck {

    public static boolean canCompleteTrips(int[][] trips, int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        if (trips == null || trips.length == 0) {
            return true;
        }
        int maxStop = 0;
        for (int[] trip : trips) {
            maxStop = Math.max(maxStop, trip[2]);
        }
        int[] delta = new int[maxStop + 1];
        for (int[] trip : trips) {
            delta[trip[1]] += trip[0];
            delta[trip[2]] -= trip[0];
        }
        int activePassengers = 0;
        for (int change : delta) {
            activePassengers += change;
            if (activePassengers > capacity) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        System.out.println("Capacity 4: " + canCompleteTrips(trips, 4)
                + ", Capacity 5: " + canCompleteTrips(trips, 5));
    }
}
