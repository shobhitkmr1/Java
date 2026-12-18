package designpatterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Fluent immutable Builder pattern constructing validated Pizza orders.
 */
public final class PizzaBuilder {

    public enum Size { SMALL, MEDIUM, LARGE }

    private final Size size;
    private final String crust;
    private final boolean extraCheese;
    private final List<String> toppings;

    private PizzaBuilder(Builder builder) {
        this.size = builder.size;
        this.crust = builder.crust;
        this.extraCheese = builder.extraCheese;
        this.toppings = Collections.unmodifiableList(new ArrayList<>(builder.toppings));
    }

    public Size getSize() { return size; }
    public String getCrust() { return crust; }
    public boolean hasExtraCheese() { return extraCheese; }
    public List<String> getToppings() { return toppings; }

    public static final class Builder {
        private final Size size;
        private String crust = "Classic";
        private boolean extraCheese;
        private final List<String> toppings = new ArrayList<>();

        public Builder(Size size) {
            if (size == null) throw new IllegalArgumentException("Pizza size is required.");
            this.size = size;
        }

        public Builder crust(String crust) {
            if (crust == null || crust.isBlank()) throw new IllegalArgumentException("Crust cannot be blank.");
            this.crust = crust.trim();
            return this;
        }

        public Builder extraCheese(boolean enabled) {
            this.extraCheese = enabled;
            return this;
        }

        public Builder addTopping(String topping) {
            if (topping != null && !topping.isBlank()) this.toppings.add(topping.trim());
            return this;
        }

        public PizzaBuilder build() {
            return new PizzaBuilder(this);
        }
    }

    public static void main(String[] args) {
        PizzaBuilder pizza = new Builder(Size.LARGE)
                .crust("Thin")
                .extraCheese(true)
                .addTopping("Mushrooms")
                .addTopping("Olives")
                .build();
        System.out.println("Pizza: " + pizza.getSize() + " " + pizza.getCrust() + " toppings=" + pizza.getToppings());
    }
}
