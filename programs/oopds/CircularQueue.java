package oopds;

import java.util.NoSuchElementException;

/**
 * Fixed-capacity FIFO circular ring-buffer queue with O(1) enqueue and dequeue.
 */
public class CircularQueue<T> {

    private final Object[] ring;
    private int head;
    private int tail;
    private int size;

    public CircularQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.ring = new Object[capacity];
    }

    public boolean enqueue(T item) {
        if (isFull()) {
            return false;
        }
        ring[tail] = item;
        tail = (tail + 1) % ring.length;
        size++;
        return true;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }
        T item = (T) ring[head];
        ring[head] = null;
        head = (head + 1) % ring.length;
        size--;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }
        return (T) ring[head];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == ring.length;
    }

    public static void main(String[] args) {
        CircularQueue<Integer> q = new CircularQueue<>(3);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Dequeue: " + q.dequeue() + ", Enqueue 40: " + q.enqueue(40) + ", Peek: " + q.peek());
    }
}
