package linkedlists;

/**
 * Finds the intersection node of two singly linked lists in O(n + m) time and O(1) space.
 */
public class IntersectionNode {

    public static class ListNode {
        public final int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode getIntersection(ListNode headA, ListNode headB) {
        ListNode pA = headA;
        ListNode pB = headB;
        while (pA != pB) {
            pA = (pA == null) ? headB : pA.next;
            pB = (pB == null) ? headA : pB.next;
        }
        return pA;
    }

    public static void main(String[] args) {
        ListNode shared = new ListNode(8);
        shared.next = new ListNode(4);
        ListNode a = new ListNode(4);
        a.next = new ListNode(1);
        a.next.next = shared;
        ListNode b = new ListNode(5);
        b.next = shared;
        System.out.println("Intersection val: " + getIntersection(a, b).val);
    }
}
