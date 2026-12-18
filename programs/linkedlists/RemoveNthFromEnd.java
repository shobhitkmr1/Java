package linkedlists;

import java.util.ArrayList;
import java.util.List;

/**
 * Removes the n-th node from the end of a linked list in a single two-pointer pass.
 */
public class RemoveNthFromEnd {

    public static class ListNode {
        public final int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode removeNth(ListNode head, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive.");
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode lead = dummy;
        ListNode lag = dummy;
        for (int i = 0; i <= n; i++) {
            if (lead == null) {
                throw new IllegalArgumentException("n exceeds list length.");
            }
            lead = lead.next;
        }
        while (lead != null) {
            lead = lead.next;
            lag = lag.next;
        }
        lag.next = lag.next.next;
        return dummy.next;
    }

    public static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) out.add(cur.val);
        return out;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        System.out.println("After removing 2nd from end: " + toList(removeNth(head, 2)));
    }
}
