import algorithms.*;
import arrays.*;
import evenorodd.EvenOrOdd;
import mathbasics.*;
import oopds.*;
import strings.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Self-contained assertion test runner verifying all 51 Java programs across
 * evenorodd, mathbasics, strings, arrays, algorithms, and oopds.
 * Run with: java -ea -cp out ProgramSuiteTest
 */
public class ProgramSuiteTest {

    private static int assertionsPassed = 0;

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Test failed: " + message);
        }
        assertionsPassed++;
    }

    private static void checkThrows(Class<? extends Throwable> expected, Runnable action, String message) {
        try {
            action.run();
        } catch (Throwable ex) {
            if (expected.isInstance(ex)) {
                assertionsPassed++;
                return;
            }
            throw new AssertionError(message + " (expected " + expected.getSimpleName() + ", got " + ex.getClass().getSimpleName() + ")", ex);
        }
        throw new AssertionError(message + " (expected exception " + expected.getSimpleName() + " was not thrown)");
    }

    private static void testEvenOrOdd() {
        check("Even".equals(EvenOrOdd.classify("0")), "EvenOrOdd 0");
        check("Odd".equals(EvenOrOdd.classify("-7")), "EvenOrOdd -7");
        check("Odd".equals(EvenOrOdd.classify("\uFEFF17")), "EvenOrOdd UTF-8 BOM");
        check("Even".equals(EvenOrOdd.classify("999999999999999999999998")), "EvenOrOdd BigInteger");
        checkThrows(IllegalArgumentException.class, () -> EvenOrOdd.classify(" "), "EvenOrOdd blank");
        checkThrows(NumberFormatException.class, () -> EvenOrOdd.classify("abc"), "EvenOrOdd invalid");
    }

    private static void testMathBasics() {
        check(!PrimeChecker.isPrime(1) && PrimeChecker.isPrime(2) && PrimeChecker.isPrime(29) && !PrimeChecker.isPrime(25), "PrimeChecker");
        check(PrimeChecker.primesUpTo(10).equals(List.of(2L, 3L, 5L, 7L)), "PrimeChecker list");

        check(FactorialCalculator.factorial(0).equals(BigInteger.ONE), "Factorial 0");
        check(FactorialCalculator.factorial(5).equals(BigInteger.valueOf(120)), "Factorial 5");
        checkThrows(IllegalArgumentException.class, () -> FactorialCalculator.factorial(-1), "Factorial negative");

        check(FibonacciGenerator.nth(0).equals(BigInteger.ZERO) && FibonacciGenerator.nth(10).equals(BigInteger.valueOf(55)), "Fibonacci nth");
        check(FibonacciGenerator.sequence(5).size() == 5, "Fibonacci sequence");

        check(GcdLcmCalculator.gcd(-48, 18) == 6 && GcdLcmCalculator.lcm(12, 18) == 36, "GcdLcm");
        check(GcdLcmCalculator.lcm(0, 15) == 0, "GcdLcm zero");

        check(PalindromeNumber.isPalindrome(12321) && !PalindromeNumber.isPalindrome(-121) && !PalindromeNumber.isPalindrome(10), "PalindromeNumber");
        check(ArmstrongNumber.isArmstrong(153) && ArmstrongNumber.isArmstrong(0) && !ArmstrongNumber.isArmstrong(154), "ArmstrongNumber");
        check(LeapYearChecker.isLeapYear(2000) && LeapYearChecker.isLeapYear(2024) && !LeapYearChecker.isLeapYear(1900), "LeapYearChecker");

        check(DigitOperations.countDigits(0) == 1 && DigitOperations.countDigits(-999) == 3, "DigitOperations count");
        check(DigitOperations.sumDigits(-1234) == 10 && DigitOperations.reverseNumber(-120) == -21, "DigitOperations sum/reverse");

        check(Math.abs(PowerCalculator.fastPow(2, -2) - 0.25) < 1e-9, "PowerCalculator fastPow");
        check(PowerCalculator.modPow(3, 13, 7) == 3, "PowerCalculator modPow");

        check("FF".equals(BaseConverter.toBase(255, 16)) && "-101".equals(BaseConverter.toBase(-5, 2)), "BaseConverter toBase");
        check(BaseConverter.fromBinary("1010") == 10, "BaseConverter fromBinary");
    }

    private static void testStrings() {
        check("avaJ".equals(StringReverser.reverse("Java")), "StringReverser");
        check(PalindromeString.isPalindrome("A man, a plan, a canal: Panama") && !PalindromeString.isPalindrome("Java"), "PalindromeString");
        check(AnagramChecker.areAnagrams("Dormitory", "Dirty room") && !AnagramChecker.areAnagrams("Java", "Lava"), "AnagramChecker");

        VowelConsonantCounter.TextStats stats = VowelConsonantCounter.analyze("Java 21!");
        check(stats.vowels() == 2 && stats.consonants() == 2 && stats.digits() == 2 && stats.whitespace() == 1, "VowelConsonantCounter");

        Map<String, Integer> freq = WordFrequencyCounter.countWords("Java and java!");
        check(freq.get("java") == 2 && freq.get("and") == 1, "WordFrequencyCounter");

        check(FirstNonRepeatingChar.findFirstUnique("swiss").orElse('\0') == 'w', "FirstNonRepeatingChar");
        check(FirstNonRepeatingChar.findFirstUnique("aabb").isEmpty(), "FirstNonRepeatingChar empty");

        check("Clean Java Code".equals(TitleCaseFormatter.toTitleCase("  clean   JAVA  code ")), "TitleCaseFormatter");
        check("a2b1c5a3".equals(StringCompressor.compress("aabcccccaaa")) && "abc".equals(StringCompressor.compress("abc")), "StringCompressor");
        check(BalancedBrackets.isBalanced("{[()]}") && !BalancedBrackets.isBalanced("{[(])}"), "BalancedBrackets");
        check("fl".equals(LongestCommonPrefix.findLongestPrefix(new String[]{"flower", "flow", "flight"})), "LongestCommonPrefix");
    }

    private static void testArrays() {
        ArrayMinMax.MinMax mm = ArrayMinMax.findMinMax(new int[]{4, -9, 22, 0});
        check(mm.min() == -9 && mm.max() == 22, "ArrayMinMax");

        check(Arrays.equals(ArrayReverser.reverse(new int[]{1, 2, 3, 4}), new int[]{4, 3, 2, 1}), "ArrayReverser");
        check(Arrays.equals(ArrayRotator.rotateRight(new int[]{1, 2, 3, 4, 5}, 2), new int[]{4, 5, 1, 2, 3}), "ArrayRotator");
        check(Arrays.equals(RemoveDuplicatesSorted.deduplicate(new int[]{1, 1, 2, 3, 3}), new int[]{1, 2, 3}), "RemoveDuplicatesSorted");
        check(SecondLargestFinder.findSecondLargest(new int[]{10, 35, 35, 22}).orElse(-1) == 22, "SecondLargestFinder");
        check(SecondLargestFinder.findSecondLargest(new int[]{5, 5, 5}).isEmpty(), "SecondLargestFinder none");
        check(MissingNumberFinder.findMissing(new int[]{3, 0, 1}) == 2, "MissingNumberFinder");
        check(Arrays.equals(TwoSumSolver.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1}), "TwoSumSolver");
        check(MaxSubarrayKadane.maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6, "MaxSubarrayKadane");

        int[][] sum = MatrixOperations.add(new int[][]{{1, 2}, {3, 4}}, new int[][]{{5, 6}, {7, 8}});
        check(sum[1][1] == 12 && MatrixOperations.transpose(new int[][]{{1, 2, 3}}).length == 3, "MatrixOperations");

        int[][] prod = MatrixMultiplier.multiply(new int[][]{{1, 2}, {3, 4}}, new int[][]{{5, 6}, {7, 8}});
        check(prod[0][0] == 19 && prod[1][1] == 50, "MatrixMultiplier");
    }

    private static void testAlgorithms() {
        check(LinearSearch.search(new int[]{5, 8, 2}, 8) == 1 && LinearSearch.search(new int[]{5, 8}, 99) == -1, "LinearSearch");
        check(BinarySearch.search(new int[]{-5, 0, 4, 9}, 4) == 2 && BinarySearch.search(new int[]{-5, 0, 4}, 3) == -1, "BinarySearch");

        int[] expected = {1, 2, 3, 4, 5};
        check(Arrays.equals(BubbleSort.sort(new int[]{5, 3, 4, 1, 2}), expected), "BubbleSort");
        check(Arrays.equals(SelectionSort.sort(new int[]{5, 3, 4, 1, 2}), expected), "SelectionSort");
        check(Arrays.equals(InsertionSort.sort(new int[]{5, 3, 4, 1, 2}), expected), "InsertionSort");
        check(Arrays.equals(MergeSort.sort(new int[]{5, 3, 4, 1, 2}), expected), "MergeSort");
        check(Arrays.equals(QuickSort.sort(new int[]{5, 3, 4, 1, 2}), expected), "QuickSort");

        check(SieveOfEratosthenes.primesUpTo(10).equals(List.of(2, 3, 5, 7)), "SieveOfEratosthenes");
        check(CoinChangeDP.minCoins(new int[]{1, 2, 5}, 11) == 3 && CoinChangeDP.minCoins(new int[]{2}, 3) == -1, "CoinChangeDP");
        check(SlidingWindowMaxSum.maxWindowSum(new int[]{2, 1, 5, 1, 3, 2}, 3) == 9, "SlidingWindowMaxSum");
    }

    private static void testOopAndDataStructures() {
        ArrayStack<Integer> stack = new ArrayStack<>(2);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        check(stack.size() == 3 && stack.pop() == 30 && stack.peek() == 20, "ArrayStack");
        stack.pop();
        stack.pop();
        checkThrows(EmptyStackException.class, stack::pop, "ArrayStack empty");

        CircularQueue<String> queue = new CircularQueue<>(2);
        check(queue.enqueue("a") && queue.enqueue("b") && !queue.enqueue("c"), "CircularQueue full");
        check("a".equals(queue.dequeue()) && queue.enqueue("c") && "b".equals(queue.peek()), "CircularQueue wrap");
        queue.dequeue();
        queue.dequeue();
        checkThrows(NoSuchElementException.class, queue::dequeue, "CircularQueue empty");

        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.append(1);
        list.append(2);
        list.prepend(0);
        list.reverse();
        check(list.toList().equals(List.of(2, 1, 0)) && list.deleteValue(1) && list.size() == 2, "SinglyLinkedList");

        MinHeap heap = new MinHeap();
        heap.insert(5);
        heap.insert(2);
        heap.insert(8);
        check(heap.extractMin() == 2 && heap.peek() == 5, "MinHeap");

        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{4, 2, 6, 1, 3}) bst.insert(v);
        check(bst.contains(3) && !bst.contains(99) && bst.inOrder().equals(List.of(1, 2, 3, 4, 6)), "BinarySearchTree");

        LRUCache<String, Integer> cache = new LRUCache<>(2);
        cache.put("x", 1);
        cache.put("y", 2);
        cache.get("x");
        cache.put("z", 3);
        check(cache.get("x") == 1 && cache.get("y") == null && cache.size() == 2, "LRUCache");

        TriePrefixTree trie = new TriePrefixTree();
        trie.insert("java");
        check(trie.search("java") && !trie.search("jav") && trie.startsWith("jav"), "TriePrefixTree");

        GraphBFSDFS graph = new GraphBFSDFS();
        graph.addEdge(0, 1, true);
        graph.addEdge(0, 2, true);
        graph.addEdge(1, 3, true);
        check(graph.bfs(0).equals(List.of(0, 1, 2, 3)) && graph.dfs(0).size() == 4, "GraphBFSDFS");

        BankAccount acct = new BankAccount("A-1", new BigDecimal("100.00"));
        acct.deposit(new BigDecimal("50.00"));
        acct.withdraw(new BigDecimal("25.00"));
        check(acct.getBalance().equals(new BigDecimal("125.00")) && acct.getLedger().size() == 3, "BankAccount");
        checkThrows(IllegalStateException.class, () -> acct.withdraw(new BigDecimal("500.00")), "BankAccount overdraft");

        List<ShapeHierarchy.Shape> shapes = List.of(
                new ShapeHierarchy.Rectangle(4, 5),
                new ShapeHierarchy.Triangle(3, 4, 5)
        );
        check(Math.abs(ShapeHierarchy.totalArea(shapes) - 26.0) < 1e-9, "ShapeHierarchy");
    }

    public static void main(String[] args) {
        testEvenOrOdd();
        testMathBasics();
        testStrings();
        testArrays();
        testAlgorithms();
        testOopAndDataStructures();
        System.out.println("ALL 51 PROGRAMS VERIFIED (" + assertionsPassed + " assertions passed)");
    }
}
