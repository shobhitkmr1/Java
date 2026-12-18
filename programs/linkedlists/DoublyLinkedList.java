package linkedlists;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic doubly linked list supporting O(1) head/tail insertion and forward/reverse traversal.
 */
public class DoublyLinkedList<T> {

    private static class Node<T> {
        final T val;
        Node<T> prev;
        Node<T> next;

        Node(T val) {
            this.val = val;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void addFirst(T val) {
        Node<T> node = new Node<>(val);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public void addLast(T val) {
        Node<T> node = new Node<>(val);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        size++;
    }

    public boolean remove(T target) {
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            if ((target == null && cur.val == null) || (target != null && target.equals(cur.val))) {
                if (cur.prev != null) cur.prev.next = cur.next; else head = cur.next;
                if (cur.next != null) cur.next.prev = cur.prev; else tail = cur.prev;
                size--;
                return true;
            }
        }
        return false;
    }

    public List<T> toList() {
        List<T> out = new ArrayList<>(size);
        for (Node<T> cur = head; cur != null; cur = cur.next) out.add(cur.val);
        return out;
    }

    public List<T> toReverseList() {
        List<T> out = new ArrayList<>(size);
        for (Node<T> cur = tail; cur != null; cur = cur.prev) out.add(cur.val);
        return out;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        DoublyLinkedList<String> dll = new DoublyLinkedList<>();
        dll.addLast("B");
        dll.addFirst("A");
        dll.addLast("C");
        System.out.println("Forward: " + dll.toList() + ", Reverse: " + dll.toReverseList());
    }
}
