package heapsgreedy;

import java.util.PriorityQueue;

/**
 * Finds the k-th largest element in an unsorted array in O(n log k) using a min-heap.
 */
public class KthLargestElement {

    public static int findKthLargest(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("k must be in [1, nums.length].");
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        System.out.println("2nd largest in [3,2,1,5,6,4]: " + findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }
}
