package designpatterns;

/**
 * Adapter pattern bridging a legacy cents-based payment gateway to a unified dollar PaymentProcessor.
 */
public class PaymentAdapter {

    public interface PaymentProcessor {
        String pay(String customerId, double dollars);
    }

    public static class LegacyGateway {
        public String chargeInCents(String account, long cents) {
            return "LEGACY_OK:" + account + ":" + cents + "c";
        }
    }

    public static class LegacyPaymentAdapter implements PaymentProcessor {
        private final LegacyGateway gateway;

        public LegacyPaymentAdapter(LegacyGateway gateway) {
            if (gateway == null) throw new IllegalArgumentException("Gateway required.");
            this.gateway = gateway;
        }

        @Override
        public String pay(String customerId, double dollars) {
            if (dollars <= 0) throw new IllegalArgumentException("Amount must be positive.");
            long cents = Math.round(dollars * 100.0);
            return gateway.chargeInCents(customerId, cents);
        }
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new LegacyPaymentAdapter(new LegacyGateway());
        System.out.println(processor.pay("CUST-9", 19.99));
    }
}
