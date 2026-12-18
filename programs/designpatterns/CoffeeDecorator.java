package designpatterns;

/**
 * Decorator pattern dynamically composing beverage descriptions and costs.
 */
public class CoffeeDecorator {

    public interface Beverage {
        String description();
        double cost();
    }

    public static class Espresso implements Beverage {
        @Override public String description() { return "Espresso"; }
        @Override public double cost() { return 2.50; }
    }

    public static abstract class AddOnDecorator implements Beverage {
        protected final Beverage base;

        protected AddOnDecorator(Beverage base) {
            if (base == null) throw new IllegalArgumentException("Base beverage cannot be null.");
            this.base = base;
        }
    }

    public static class Milk extends AddOnDecorator {
        public Milk(Beverage base) { super(base); }
        @Override public String description() { return base.description() + ", Milk"; }
        @Override public double cost() { return base.cost() + 0.60; }
    }

    public static class Caramel extends AddOnDecorator {
        public Caramel(Beverage base) { super(base); }
        @Override public String description() { return base.description() + ", Caramel"; }
        @Override public double cost() { return base.cost() + 0.85; }
    }

    public static void main(String[] args) {
        Beverage order = new Caramel(new Milk(new Espresso()));
        System.out.printf("%s -> $%.2f%n", order.description(), order.cost());
    }
}
