package oopds;

import java.util.Arrays;
import java.util.EmptyStackException;

/**
 * Dynamically resizing generic LIFO stack backed by an object array.
 */
public class ArrayStack<T> {

    private Object[] data;
    private int size;

    public ArrayStack() {
        this(8);
    }

    public ArrayStack(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.data = new Object[initialCapacity];
    }

    public void push(T item) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size++] = item;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T item = (T) data[--size];
        data[size] = null;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return (T) data[size - 1];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public static void main(String[] args) {
        ArrayStack<String> stack = new ArrayStack<>();
        stack.push("Java");
        stack.push("Structures");
        System.out.println("Top: " + stack.peek() + ", Popped: " + stack.pop() + ", Size: " + stack.size());
    }
}
