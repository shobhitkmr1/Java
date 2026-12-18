package oopds;

import java.util.ArrayList;
import java.util.List;

/**
 * Singly linked list supporting prepend, append, value deletion, and in-place reversal.
 */
public class SinglyLinkedList<T> {

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> head;
    private int size;

    public void prepend(T value) {
        head = new Node<>(value, head);
        size++;
    }

    public void append(T value) {
        Node<T> node = new Node<>(value, null);
        if (head == null) {
            head = node;
        } else {
            Node<T> cur = head;
            while (cur.next != null) {
                cur = cur.next;
            }
            cur.next = node;
        }
        size++;
    }

    public boolean deleteValue(T target) {
        if (head == null) {
            return false;
        }
        if ((target == null && head.value == null) || (target != null && target.equals(head.value))) {
            head = head.next;
            size--;
            return true;
        }
        Node<T> prev = head;
        Node<T> cur = head.next;
        while (cur != null) {
            if ((target == null && cur.value == null) || (target != null && target.equals(cur.value))) {
                prev.next = cur.next;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    public void reverse() {
        Node<T> prev = null;
        Node<T> cur = head;
        while (cur != null) {
            Node<T> next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    public List<T> toList() {
        List<T> list = new ArrayList<>(size);
        Node<T> cur = head;
        while (cur != null) {
            list.add(cur.value);
            cur = cur.next;
        }
        return list;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.append(1);
        list.append(2);
        list.prepend(0);
        list.reverse();
        System.out.println("Reversed list: " + list.toList());
    }
}
