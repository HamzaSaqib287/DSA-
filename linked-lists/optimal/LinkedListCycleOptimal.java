// Time: O(n)  Space: O(1)
// Optimal: Floyd's cycle detection — fast pointer moves 2 steps, slow 1 step.
// If there's a cycle they will eventually meet.
class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

public class LinkedListCycleOptimal {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true; // pointers met — cycle exists
        }
        return false;
    }
    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        ListNode n1 = new ListNode(2); ListNode n2 = new ListNode(0); ListNode n3 = new ListNode(-4);
        head.next = n1; n1.next = n2; n2.next = n3; n3.next = n1;
        System.out.println(new LinkedListCycleOptimal().hasCycle(head)); // true
    }
}
