import collectionsutils.*;
import designpatterns.*;
import heapsgreedy.*;
import intervals.*;
import matrices.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Automated tests for intervals, heapsgreedy, matrices, designpatterns, and collectionsutils (50 programs).
 */
public final class Batch2Test {

    private Batch2Test() {}

    public static void runAll() {
        testIntervals();
        testHeapsGreedy();
        testMatrices();
        testDesignPatterns();
        testCollectionsUtils();
    }

    private static void testIntervals() {
        TestAssert.check(Arrays.deepEquals(
                MergeIntervals.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}}),
                new int[][]{{1, 6}, {8, 10}}
        ), "MergeIntervals");
        TestAssert.check(Arrays.deepEquals(
                InsertInterval.insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5}),
                new int[][]{{1, 5}, {6, 9}}
        ), "InsertInterval");
        TestAssert.check(NonOverlappingIntervals.minRemovals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}) == 1, "NonOverlappingIntervals");
        TestAssert.check(!MeetingRooms.canAttendAll(new int[][]{{0, 30}, {5, 10}})
                && MeetingRooms.minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}) == 2, "MeetingRooms");
        TestAssert.check(Arrays.deepEquals(
                IntervalIntersection.intersect(new int[][]{{0, 2}, {5, 10}}, new int[][]{{1, 5}, {8, 12}}),
                new int[][]{{1, 2}, {5, 5}, {8, 10}}
        ), "IntervalIntersection");
        TestAssert.check(SummaryRanges.summarize(new int[]{0, 1, 2, 4, 5, 7}).equals(List.of("0->2", "4->5", "7")), "SummaryRanges");
        TestAssert.check(MinimumArrowsBalloons.findMinArrows(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}}) == 2, "MinimumArrowsBalloons");

        List<int[]> free = EmployeeFreeTime.findCommonFreeTime(List.of(
                List.of(new int[]{1, 2}, new int[]{5, 6}),
                List.of(new int[]{1, 3}),
                List.of(new int[]{4, 10})
        ));
        TestAssert.check(free.size() == 1 && Arrays.equals(free.get(0), new int[]{3, 4}), "EmployeeFreeTime");

        TestAssert.check(!CarPoolingCheck.canCompleteTrips(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4)
                && CarPoolingCheck.canCompleteTrips(new int[][]{{2, 1, 5}, {3, 3, 7}}, 5), "CarPoolingCheck");
        TestAssert.check(Arrays.equals(
                CorporateFlightBookings.computeSeats(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5),
                new int[]{10, 55, 45, 25, 25}
        ), "CorporateFlightBookings");
    }

    private static void testHeapsGreedy() {
        TestAssert.check(KthLargestElement.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) == 5, "KthLargestElement");
        TestAssert.check(Arrays.equals(TopKFrequentElements.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2), new int[]{1, 2}), "TopKFrequentElements");

        MedianStream ms = new MedianStream();
        ms.addNum(1);
        ms.addNum(2);
        TestAssert.check(Math.abs(ms.findMedian() - 1.5) < 1e-9, "MedianStream even");
        ms.addNum(3);
        TestAssert.check(Math.abs(ms.findMedian() - 2.0) < 1e-9, "MedianStream odd");

        TestAssert.check(TaskScheduler.leastIntervals(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2) == 8, "TaskScheduler");
        TestAssert.check(JumpGameSolver.canJump(new int[]{2, 3, 1, 1, 4}) && JumpGameSolver.minJumps(new int[]{2, 3, 1, 1, 4}) == 2, "JumpGameSolver");
        TestAssert.check(GasStationCircuit.canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}) == 3, "GasStationCircuit");
        TestAssert.check(ActivitySelection.selectMaxActivities(List.of(
                new ActivitySelection.Activity("A", 1, 4),
                new ActivitySelection.Activity("B", 3, 5),
                new ActivitySelection.Activity("C", 5, 7)
        )).size() == 2, "ActivitySelection");
        TestAssert.check(Math.abs(FractionalKnapsack.maxValue(List.of(
                new FractionalKnapsack.Item(10, 60),
                new FractionalKnapsack.Item(20, 100),
                new FractionalKnapsack.Item(30, 120)
        ), 50) - 240.0) < 1e-9, "FractionalKnapsack");
        TestAssert.check(Arrays.equals(
                MergeKSortedArrays.merge(new int[][]{{1, 4, 7}, {2, 5, 8}, {3, 6, 9}}),
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}
        ), "MergeKSortedArrays");
        TestAssert.check(CandyDistribution.minCandies(new int[]{1, 0, 2}) == 5, "CandyDistribution");
    }

    private static void testMatrices() {
        TestAssert.check(SpiralMatrix.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}})
                .equals(List.of(1, 2, 3, 6, 9, 8, 7, 4, 5)), "SpiralMatrix");
        TestAssert.check(Arrays.deepEquals(
                RotateMatrix90.rotateClockwise(new int[][]{{1, 2}, {3, 4}}),
                new int[][]{{3, 1}, {4, 2}}
        ), "RotateMatrix90");
        TestAssert.check(Arrays.deepEquals(
                SetMatrixZeroes.setZeroes(new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}),
                new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}
        ), "SetMatrixZeroes");
        TestAssert.check(SearchSortedMatrix.contains(new int[][]{{1, 4, 7}, {2, 5, 8}}, 5)
                && !SearchSortedMatrix.contains(new int[][]{{1, 4, 7}, {2, 5, 8}}, 99), "SearchSortedMatrix");
        TestAssert.check(NumberOfIslands.countIslands(new char[][]{{'1', '1', '0'}, {'0', '0', '1'}}) == 2, "NumberOfIslands");
        TestAssert.check(FloodFill.fill(new int[][]{{1, 1, 0}, {1, 0, 0}}, 0, 0, 2)[1][0] == 2, "FloodFill");
        TestAssert.check(RottingOranges.minutesToRot(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}) == 4, "RottingOranges");
        TestAssert.check(Arrays.equals(
                DiagonalTraverse.findDiagonalOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}),
                new int[]{1, 2, 4, 7, 5, 3, 6, 8, 9}
        ), "DiagonalTraverse");

        char[][] sudoku = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        TestAssert.check(ValidSudoku.isValid(sudoku), "ValidSudoku");
        TestAssert.check(PascalsTriangle.generate(4).get(3).equals(List.of(1, 3, 3, 1)), "PascalsTriangle");
    }

    private static void testDesignPatterns() {
        TestAssert.check(ThreadSafeSingleton.getInstance() == ThreadSafeSingleton.getInstance(), "ThreadSafeSingleton");

        PizzaBuilder pizza = new PizzaBuilder.Builder(PizzaBuilder.Size.LARGE)
                .crust("Thin").extraCheese(true).addTopping("Olives").build();
        TestAssert.check(pizza.getToppings().equals(List.of("Olives")) && pizza.hasExtraCheese(), "PizzaBuilder");

        TestAssert.check(NotificationFactory.create(NotificationFactory.Channel.SMS).send("999", "Hi").contains("SMS"), "NotificationFactory");
        TestAssert.check(PricingStrategy.checkout(new BigDecimal("100.00"), PricingStrategy.percentageDiscount(15))
                .equals(new BigDecimal("85.00")), "PricingStrategy");

        List<String> events = new ArrayList<>();
        EventObserver bus = new EventObserver();
        bus.subscribe("x", events::add);
        TestAssert.check(bus.publish("x", "ev1") == 1 && events.equals(List.of("ev1")), "EventObserver");

        CoffeeDecorator.Beverage coffee = new CoffeeDecorator.Caramel(new CoffeeDecorator.Milk(new CoffeeDecorator.Espresso()));
        TestAssert.check(Math.abs(coffee.cost() - 3.95) < 1e-9 && coffee.description().contains("Caramel"), "CoffeeDecorator");

        PaymentAdapter.PaymentProcessor pay = new PaymentAdapter.LegacyPaymentAdapter(new PaymentAdapter.LegacyGateway());
        TestAssert.check("LEGACY_OK:C1:1999c".equals(pay.pay("C1", 19.99)), "PaymentAdapter");

        CommandHistory.TextBuffer buf = new CommandHistory.TextBuffer();
        CommandHistory hist = new CommandHistory();
        hist.execute(new CommandHistory.AppendCommand(buf, "Hi"));
        hist.execute(new CommandHistory.AppendCommand(buf, "!"));
        hist.undo();
        TestAssert.check("Hi".equals(buf.getText()), "CommandHistory undo");
        hist.redo();
        TestAssert.check("Hi!".equals(buf.getText()), "CommandHistory redo");

        OrderStateMachine order = new OrderStateMachine();
        order.pay();
        order.ship();
        order.deliver();
        TestAssert.check(order.getStatus() == OrderStateMachine.Status.DELIVERED, "OrderStateMachine");
        TestAssert.checkThrows(IllegalStateException.class, order::cancel, "OrderStateMachine invalid cancel");

        long[] clock = {0L};
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(2, 1.0, () -> clock[0]);
        TestAssert.check(limiter.tryAcquire() && limiter.tryAcquire() && !limiter.tryAcquire(), "TokenBucket deplete");
        clock[0] = 1_000_000_000L;
        TestAssert.check(limiter.tryAcquire(), "TokenBucket refill");
    }

    private static void testCollectionsUtils() {
        TestAssert.check(Math.abs(MedianOfTwoSortedArrays.findMedian(new int[]{1, 2}, new int[]{3, 4}) - 2.5) < 1e-9, "MedianOfTwoSortedArrays");
        TestAssert.check(GroupAnagrams.group(new String[]{"eat", "tea", "bat"}).size() == 2, "GroupAnagrams");
        TestAssert.check(SubarraySumEqualsK.countSubarrays(new int[]{1, 1, 1}, 2) == 2, "SubarraySumEqualsK");
        TestAssert.check(LongestConsecutiveSeq.longestStreak(new int[]{100, 4, 200, 1, 3, 2}) == 4, "LongestConsecutiveSeq");
        TestAssert.check(ValidNumberParser.isNumber("-12.3e4") && !ValidNumberParser.isNumber("1e"), "ValidNumberParser");
        TestAssert.check("MCMXCIV".equals(RomanNumeralConverter.toRoman(1994))
                && RomanNumeralConverter.fromRoman("MCMXCIV") == 1994, "RomanNumeralConverter");
        TestAssert.check(DateIntervalCalculator.countBusinessDays(LocalDate.of(2026, 12, 14), LocalDate.of(2026, 12, 20)) == 5L, "DateIntervalCalculator business");
        TestAssert.check(DateIntervalCalculator.calculateAgeYears(LocalDate.of(2000, 1, 1), LocalDate.of(2026, 12, 18)) == 26, "DateIntervalCalculator age");
        TestAssert.check(CsvLineParser.parseLine("1,\"A, \"\"B\"\"\",C").equals(List.of("1", "A, \"B\"", "C")), "CsvLineParser");

        Map<String, List<String>> qp = UrlQueryParser.parse("https://example.com?q=pc+games&tag=a&tag=b");
        TestAssert.check(qp.get("q").equals(List.of("pc games")) && qp.get("tag").equals(List.of("a", "b")), "UrlQueryParser");

        List<StreamStatistics.Sale> sales = List.of(
                new StreamStatistics.Sale("Books", 20.0),
                new StreamStatistics.Sale("Games", 50.0),
                new StreamStatistics.Sale("Books", 10.0)
        );
        TestAssert.check(StreamStatistics.topSales(sales, 1).get(0).amount() == 50.0
                && StreamStatistics.summarizeByCategory(sales).get("Books").getCount() == 2, "StreamStatistics");
    }
}
