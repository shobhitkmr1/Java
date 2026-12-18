package designpatterns;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Strategy pattern decoupling checkout calculation from interchangeable pricing policies.
 */
public class PricingStrategy {

    @FunctionalInterface
    public interface DiscountPolicy {
        BigDecimal apply(BigDecimal amount);
    }

    public static DiscountPolicy noDiscount() {
        return amount -> amount;
    }

    public static DiscountPolicy percentageDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent must be in [0, 100].");
        }
        BigDecimal factor = BigDecimal.valueOf(100 - percent).divide(BigDecimal.valueOf(100));
        return amount -> amount.multiply(factor).setScale(2, RoundingMode.HALF_UP);
    }

    public static DiscountPolicy flatDiscount(BigDecimal deduction) {
        if (deduction == null || deduction.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Deduction cannot be negative.");
        }
        return amount -> amount.subtract(deduction).max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal checkout(BigDecimal subtotal, DiscountPolicy policy) {
        if (subtotal == null || subtotal.compareTo(BigDecimal.ZERO) < 0 || policy == null) {
            throw new IllegalArgumentException("Invalid subtotal or policy.");
        }
        return policy.apply(subtotal);
    }

    public static void main(String[] args) {
        BigDecimal price = new BigDecimal("200.00");
        System.out.println("20% off: " + checkout(price, percentageDiscount(20)));
        System.out.println("$35 off: " + checkout(price, flatDiscount(new BigDecimal("35.00"))));
    }
}
