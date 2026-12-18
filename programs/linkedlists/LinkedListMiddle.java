package linkedlists;

/**
 * Finds the middle node of a singly linked list using fast/slow pointer traversal.
 */
public class LinkedListMiddle {

    public static class ListNode {
        public final int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Returns the middle node (second middle for even-length lists).
     */
    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(10);
        head.next = new ListNode(20);
        head.next.next = new ListNode(30);
        head.next.next.next = new ListNode(40);
        System.out.println("Middle value: " + findMiddle(head).val);
    }
}
