package mathbasics;

import java.util.ArrayList;
import java.util.List;

/**
 * Deterministic primality test and prime range enumeration using trial division up to sqrt(n).
 */
public class PrimeChecker {

    /**
     * Returns true if {@code n} is a prime number.
     */
    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        if (n == 2 || n == 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Lists all primes in the inclusive interval [2, limit].
     */
    public static List<Long> primesUpTo(long limit) {
        List<Long> primes = new ArrayList<>();
        for (long candidate = 2; candidate <= limit; candidate++) {
            if (isPrime(candidate)) {
                primes.add(candidate);
            }
        }
        return primes;
    }

    public static void main(String[] args) {
        long n = args.length > 0 ? Long.parseLong(args[0]) : 29L;
        System.out.println(n + " is prime: " + isPrime(n));
        System.out.println("Primes up to 30: " + primesUpTo(30));
    }
}
