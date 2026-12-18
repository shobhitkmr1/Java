package mathbasics;

/**
 * Validates leap years according to the Gregorian calendar rules.
 */
public class LeapYearChecker {

    /**
     * Returns true if {@code year} is a leap year (divisible by 400, or by 4 and not 100).
     */
    public static boolean isLeapYear(int year) {
        if (year <= 0) {
            throw new IllegalArgumentException("Year must be positive: " + year);
        }
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        int year = args.length > 0 ? Integer.parseInt(args[0]) : 2024;
        System.out.println(year + " is leap year: " + isLeapYear(year));
    }
}
