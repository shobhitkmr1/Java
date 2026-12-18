package intervals;

import java.util.Arrays;

/**
 * Computes total seats reserved per flight across 1-indexed range bookings via prefix difference array.
 */
public class CorporateFlightBookings {

    /**
     * Bookings have format {@code [firstFlight, lastFlight, seats]} (1-indexed).
     */
    public static int[] computeSeats(int[][] bookings, int flights) {
        if (flights < 0) {
            throw new IllegalArgumentException("Flight count cannot be negative.");
        }
        int[] diff = new int[flights];
        if (bookings != null) {
            for (int[] b : bookings) {
                int startIdx = b[0] - 1;
                int endIdx = b[1] - 1;
                int seats = b[2];
                diff[startIdx] += seats;
                if (endIdx + 1 < flights) {
                    diff[endIdx + 1] -= seats;
                }
            }
        }
        for (int i = 1; i < flights; i++) {
            diff[i] += diff[i - 1];
        }
        return diff;
    }

    public static void main(String[] args) {
        int[][] bookings = {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}};
        System.out.println("Seats per flight: " + Arrays.toString(computeSeats(bookings, 5)));
    }
}
