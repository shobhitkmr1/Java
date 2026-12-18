package mathbasics;

/**
 * Checks whether a non-negative integer equals the sum of its digits raised to the digit count.
 */
public class ArmstrongNumber {

    /**
     * Returns true if {@code n} is an Armstrong (narcissistic) number.
     */
    public static boolean isArmstrong(int n) {
        if (n < 0) {
            return false;
        }
        int digits = n == 0 ? 1 : (int) Math.log10(n) + 1;
        long sum = 0;
        int temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.round(Math.pow(digit, digits));
            temp /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 153;
        System.out.println(n + " is Armstrong: " + isArmstrong(n));
    }
}
