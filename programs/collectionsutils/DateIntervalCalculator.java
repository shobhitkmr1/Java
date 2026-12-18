package collectionsutils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;

/**
 * Date arithmetic utility using java.time.LocalDate for business days and age calculations.
 */
public class DateIntervalCalculator {

    /**
     * Counts weekday (Mon–Fri) dates in the inclusive range [start, end].
     */
    public static long countBusinessDays(LocalDate start, LocalDate end) {
        if (start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("Expected non-null dates with start <= end.");
        }
        long businessDays = 0;
        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
            DayOfWeek dow = d.getDayOfWeek();
            if (dow != DayOfWeek.SATURDAY && dow != DayOfWeek.SUNDAY) {
                businessDays++;
            }
        }
        return businessDays;
    }

    /**
     * Computes completed years between {@code birthDate} and {@code referenceDate}.
     */
    public static int calculateAgeYears(LocalDate birthDate, LocalDate referenceDate) {
        if (birthDate == null || referenceDate == null || referenceDate.isBefore(birthDate)) {
            throw new IllegalArgumentException("Reference date must be on or after birth date.");
        }
        return Period.between(birthDate, referenceDate).getYears();
    }

    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2026, 12, 14);
        LocalDate end = LocalDate.of(2026, 12, 20);
        System.out.println("Business days (Mon-Sun): " + countBusinessDays(start, end));
    }
}
