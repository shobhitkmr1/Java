package heapsgreedy;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Maintains a running median over a dynamic stream of numbers in O(log n) per insertion.
 */
public class MedianStream {

    private final PriorityQueue<Integer> lowerMax = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> upperMin = new PriorityQueue<>();

    public void addNum(int num) {
        lowerMax.offer(num);
        upperMin.offer(lowerMax.poll());
        if (upperMin.size() > lowerMax.size()) {
            lowerMax.offer(upperMin.poll());
        }
    }

    public double findMedian() {
        if (lowerMax.isEmpty()) {
            throw new IllegalStateException("Stream is empty.");
        }
        if (lowerMax.size() > upperMin.size()) {
            return lowerMax.peek();
        }
        return (lowerMax.peek() + upperMin.peek()) / 2.0;
    }

    public static void main(String[] args) {
        MedianStream ms = new MedianStream();
        ms.addNum(1);
        ms.addNum(2);
        System.out.println("Median(1,2): " + ms.findMedian());
        ms.addNum(3);
        System.out.println("Median(1,2,3): " + ms.findMedian());
    }
}
