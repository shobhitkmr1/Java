package collectionsutils;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Demonstrates Java Stream analytics: summary statistics, category grouping, and top-N sorting.
 */
public class StreamStatistics {

    public record Sale(String category, double amount) {}

    public static Map<String, DoubleSummaryStatistics> summarizeByCategory(List<Sale> sales) {
        if (sales == null || sales.isEmpty()) {
            return Map.of();
        }
        return sales.stream().collect(
                Collectors.groupingBy(Sale::category, Collectors.summarizingDouble(Sale::amount))
        );
    }

    public static List<Sale> topSales(List<Sale> sales, int limit) {
        if (sales == null || limit <= 0) {
            return List.of();
        }
        return sales.stream()
                .sorted(Comparator.comparingDouble(Sale::amount).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Sale> sales = List.of(
                new Sale("Books", 25.0),
                new Sale("Games", 60.0),
                new Sale("Books", 15.0),
                new Sale("Games", 45.0)
        );
        System.out.println("Top 2 sales: " + topSales(sales, 2));
        System.out.println("Books avg: " + summarizeByCategory(sales).get("Books").getAverage());
    }
}
