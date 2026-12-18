import bitmanipulation.*;
import dp.*;
import linkedlists.*;
import recursion.*;
import treesgraphs.*;

import java.util.Arrays;
import java.util.List;

/**
 * Automated tests for recursion, dp, bitmanipulation, treesgraphs, and linkedlists (50 programs).
 */
public final class Batch1Test {

    private Batch1Test() {}

    public static void runAll() {
        testRecursion();
        testDp();
        testBitManipulation();
        testTreesGraphs();
        testLinkedLists();
    }

    private static void testRecursion() {
        TestAssert.check(TowerOfHanoi.solve(3, 'A', 'C', 'B').size() == 7, "TowerOfHanoi");
        TestAssert.check(RecursivePalindrome.isPalindrome("racecar") && !RecursivePalindrome.isPalindrome("java"), "RecursivePalindrome");
        TestAssert.check(RecursiveSumOfDigits.sumDigits(-9875) == 29 && RecursiveSumOfDigits.digitalRoot(9875) == 2, "RecursiveSumOfDigits");
        TestAssert.check(SubsetGenerator.generateSubsets(new int[]{1, 2, 3}).size() == 8, "SubsetGenerator");
        TestAssert.check(PermutationGenerator.permuteUnique(new int[]{1, 1, 2}).size() == 3, "PermutationGenerator");
        TestAssert.check(ParenthesesGenerator.generate(3).size() == 5, "ParenthesesGenerator");
        TestAssert.check(NQueensSolver.solveNQueens(4).size() == 2, "NQueensSolver");
        TestAssert.check(GridUniquePaths.countPaths(3, 7) == 28L, "GridUniquePaths");
        TestAssert.check(JosephusSolver.findSurvivor(7, 3) == 4, "JosephusSolver");
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        TestAssert.check(WordSearchGrid.exists(board, "ABCCED") && !WordSearchGrid.exists(board, "ABCB"), "WordSearchGrid");
    }

    private static void testDp() {
        TestAssert.check(ClimbingStairs.countWays(6) == 13L, "ClimbingStairs");
        TestAssert.check(HouseRobber.maxRob(new int[]{2, 7, 9, 3, 1}) == 12, "HouseRobber");
        TestAssert.check(Knapsack01.maxValue(new int[]{1, 3, 4, 5}, new int[]{1, 4, 5, 7}, 7) == 9, "Knapsack01");
        TestAssert.check(LongestCommonSubsequence.findLcs("ABCBDAB", "BDCAB").length() == 4, "LCS");
        TestAssert.check(LongestIncreasingSubseq.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) == 4, "LIS");
        TestAssert.check(EditDistance.minDistance("horse", "ros") == 3, "EditDistance");
        TestAssert.check(PartitionEqualSubsetSum.canPartition(new int[]{1, 5, 11, 5})
                && !PartitionEqualSubsetSum.canPartition(new int[]{1, 2, 3, 5}), "PartitionEqualSubsetSum");
        TestAssert.check(UniquePathsWithObstacles.countPaths(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}) == 2, "UniquePathsWithObstacles");
        TestAssert.check(RodCutting.maxRevenue(new int[]{1, 5, 8, 9, 10, 17, 17, 20}) == 22, "RodCutting");
        TestAssert.check(MatrixChainOrder.minMultiplications(new int[]{40, 20, 30, 10, 30}) == 26000, "MatrixChainOrder");
    }

    private static void testBitManipulation() {
        TestAssert.check(CountSetBits.countOnes(29) == 4, "CountSetBits");
        TestAssert.check(PowerOfTwoChecker.isPowerOfTwo(16) && PowerOfTwoChecker.isPowerOfFour(16)
                && !PowerOfTwoChecker.isPowerOfFour(8), "PowerOfTwoChecker");
        TestAssert.check(SingleNumberFinder.findSingle(new int[]{4, 1, 2, 1, 2}) == 4, "SingleNumberFinder single");
        TestAssert.check(Arrays.equals(SingleNumberFinder.findTwoSingles(new int[]{1, 2, 1, 3, 2, 5}), new int[]{3, 5}), "SingleNumberFinder two");
        TestAssert.check(BitSwapper.swapEvenOddBits(23) == 43, "BitSwapper");
        TestAssert.check(Arrays.equals(MissingAndRepeating.find(new int[]{3, 1, 2, 5, 3}), new int[]{4, 3}), "MissingAndRepeating");
        TestAssert.check(ReverseBits.reverse32(43261596) == 964176192, "ReverseBits");
        TestAssert.check(BitwiseRangeAnd.rangeBitwiseAnd(5, 7) == 4, "BitwiseRangeAnd");
        TestAssert.check(GrayCodeGenerator.generate(2).equals(List.of(0, 1, 3, 2)), "GrayCodeGenerator");
        TestAssert.check(HammingDistance.distance(1, 4) == 2, "HammingDistance");
        TestAssert.check(SubsetXorSum.sumAllSubsetXors(new int[]{5, 1, 6}) == 28, "SubsetXorSum");
    }

    private static void testTreesGraphs() {
        BinaryTreeHeight.TreeNode hRoot = new BinaryTreeHeight.TreeNode(1);
        hRoot.left = new BinaryTreeHeight.TreeNode(2);
        hRoot.left.left = new BinaryTreeHeight.TreeNode(3);
        TestAssert.check(BinaryTreeHeight.maxDepth(hRoot) == 3 && BinaryTreeHeight.countNodes(hRoot) == 3, "BinaryTreeHeight");

        TreeLevelOrder.TreeNode lRoot = new TreeLevelOrder.TreeNode(3);
        lRoot.left = new TreeLevelOrder.TreeNode(9);
        lRoot.right = new TreeLevelOrder.TreeNode(20);
        TestAssert.check(TreeLevelOrder.traverse(lRoot).equals(List.of(List.of(3), List.of(9, 20))), "TreeLevelOrder");

        LowestCommonAncestor.TreeNode lcaRoot = new LowestCommonAncestor.TreeNode(3);
        LowestCommonAncestor.TreeNode p = new LowestCommonAncestor.TreeNode(5);
        LowestCommonAncestor.TreeNode q = new LowestCommonAncestor.TreeNode(1);
        lcaRoot.left = p;
        lcaRoot.right = q;
        TestAssert.check(LowestCommonAncestor.findLCA(lcaRoot, p, q) == lcaRoot, "LowestCommonAncestor");

        InvertBinaryTree.TreeNode inv = new InvertBinaryTree.TreeNode(1);
        inv.left = new InvertBinaryTree.TreeNode(2);
        inv.right = new InvertBinaryTree.TreeNode(3);
        InvertBinaryTree.invert(inv);
        TestAssert.check(inv.left.val == 3 && inv.right.val == 2, "InvertBinaryTree");

        ValidateBST.TreeNode bst = new ValidateBST.TreeNode(5);
        bst.left = new ValidateBST.TreeNode(3);
        bst.right = new ValidateBST.TreeNode(8);
        TestAssert.check(ValidateBST.isValidBST(bst), "ValidateBST valid");
        bst.right.left = new ValidateBST.TreeNode(4);
        TestAssert.check(!ValidateBST.isValidBST(bst), "ValidateBST invalid");

        TestAssert.check(TopologicalSort.sort(4, new int[][]{{0, 1}, {1, 2}, {2, 3}}).equals(List.of(0, 1, 2, 3)), "TopologicalSort");
        TestAssert.checkThrows(IllegalStateException.class, () -> TopologicalSort.sort(2, new int[][]{{0, 1}, {1, 0}}), "TopologicalSort cycle");

        TestAssert.check(CycleDetectorDirected.hasCycle(3, new int[][]{{0, 1}, {1, 2}, {2, 0}})
                && !CycleDetectorDirected.hasCycle(3, new int[][]{{0, 1}, {1, 2}}), "CycleDetectorDirected");
        TestAssert.check(ConnectedComponents.countComponents(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}) == 2, "ConnectedComponents");
        TestAssert.check(Arrays.equals(
                DijkstraShortestPath.shortestPaths(4, new int[][]{{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}}, 0),
                new int[]{0, 3, 1, 4}
        ), "DijkstraShortestPath");

        DisjointSetUnion dsu = new DisjointSetUnion(4);
        dsu.union(0, 1);
        dsu.union(2, 3);
        TestAssert.check(dsu.connected(0, 1) && !dsu.connected(0, 2) && dsu.getComponentCount() == 2, "DisjointSetUnion");
    }

    private static void testLinkedLists() {
        LinkedListCycle.ListNode cyc = new LinkedListCycle.ListNode(1);
        cyc.next = new LinkedListCycle.ListNode(2);
        TestAssert.check(!LinkedListCycle.hasCycle(cyc), "LinkedListCycle false");
        cyc.next.next = cyc;
        TestAssert.check(LinkedListCycle.hasCycle(cyc), "LinkedListCycle true");

        LinkedListMiddle.ListNode mid = new LinkedListMiddle.ListNode(1);
        mid.next = new LinkedListMiddle.ListNode(2);
        mid.next.next = new LinkedListMiddle.ListNode(3);
        TestAssert.check(LinkedListMiddle.findMiddle(mid).val == 2, "LinkedListMiddle");

        MergeSortedLists.ListNode m1 = new MergeSortedLists.ListNode(1);
        m1.next = new MergeSortedLists.ListNode(4);
        MergeSortedLists.ListNode m2 = new MergeSortedLists.ListNode(2);
        m2.next = new MergeSortedLists.ListNode(3);
        TestAssert.check(MergeSortedLists.toList(MergeSortedLists.merge(m1, m2)).equals(List.of(1, 2, 3, 4)), "MergeSortedLists");

        RemoveNthFromEnd.ListNode rn = new RemoveNthFromEnd.ListNode(1);
        rn.next = new RemoveNthFromEnd.ListNode(2);
        rn.next.next = new RemoveNthFromEnd.ListNode(3);
        TestAssert.check(RemoveNthFromEnd.toList(RemoveNthFromEnd.removeNth(rn, 2)).equals(List.of(1, 3)), "RemoveNthFromEnd");

        PalindromeLinkedList.ListNode pl = new PalindromeLinkedList.ListNode(1);
        pl.next = new PalindromeLinkedList.ListNode(2);
        pl.next.next = new PalindromeLinkedList.ListNode(1);
        TestAssert.check(PalindromeLinkedList.isPalindrome(pl), "PalindromeLinkedList");

        DoublyLinkedList<String> dll = new DoublyLinkedList<>();
        dll.addLast("B");
        dll.addFirst("A");
        dll.addLast("C");
        TestAssert.check(dll.toList().equals(List.of("A", "B", "C")) && dll.toReverseList().equals(List.of("C", "B", "A")), "DoublyLinkedList");
        dll.remove("B");
        TestAssert.check(dll.size() == 2 && dll.toList().equals(List.of("A", "C")), "DoublyLinkedList remove");

        ReverseKGroup.ListNode rk = new ReverseKGroup.ListNode(1);
        rk.next = new ReverseKGroup.ListNode(2);
        rk.next.next = new ReverseKGroup.ListNode(3);
        rk.next.next.next = new ReverseKGroup.ListNode(4);
        TestAssert.check(ReverseKGroup.toList(ReverseKGroup.reverseKGroup(rk, 2)).equals(List.of(2, 1, 4, 3)), "ReverseKGroup");

        IntersectionNode.ListNode shared = new IntersectionNode.ListNode(8);
        IntersectionNode.ListNode ia = new IntersectionNode.ListNode(1);
        ia.next = shared;
        IntersectionNode.ListNode ib = new IntersectionNode.ListNode(2);
        ib.next = shared;
        TestAssert.check(IntersectionNode.getIntersection(ia, ib) == shared, "IntersectionNode");

        SortLinkedList.ListNode sl = new SortLinkedList.ListNode(4);
        sl.next = new SortLinkedList.ListNode(1);
        sl.next.next = new SortLinkedList.ListNode(3);
        TestAssert.check(SortLinkedList.toList(SortLinkedList.sort(sl)).equals(List.of(1, 3, 4)), "SortLinkedList");

        AddTwoNumbersList.ListNode a1 = new AddTwoNumbersList.ListNode(2);
        a1.next = new AddTwoNumbersList.ListNode(4);
        AddTwoNumbersList.ListNode a2 = new AddTwoNumbersList.ListNode(5);
        a2.next = new AddTwoNumbersList.ListNode(6);
        TestAssert.check(AddTwoNumbersList.toList(AddTwoNumbersList.add(a1, a2)).equals(List.of(7, 0, 1)), "AddTwoNumbersList");
    }
}
