package heapsgreedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Solves the Fractional Knapsack problem greedily by descending value-to-weight ratio.
 */
public class FractionalKnapsack {

    public record Item(double weight, double value) {}

    public static double maxValue(List<Item> items, double capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        if (items == null || items.isEmpty() || capacity == 0) {
            return 0.0;
        }
        List<Item> sorted = new ArrayList<>(items);
        sorted.sort((a, b) -> Double.compare(b.value / b.weight, a.value / a.weight));

        double remaining = capacity;
        double totalValue = 0.0;
        for (Item item : sorted) {
            if (item.weight <= 0) {
                throw new IllegalArgumentException("Item weight must be positive.");
            }
            if (remaining >= item.weight) {
                totalValue += item.value;
                remaining -= item.weight;
            } else {
                totalValue += (item.value / item.weight) * remaining;
                break;
            }
        }
        return totalValue;
    }

    public static void main(String[] args) {
        List<Item> items = List.of(new Item(10, 60), new Item(20, 100), new Item(30, 120));
        System.out.printf("Max fractional value (cap=50): %.2f%n", maxValue(items, 50));
    }
}
