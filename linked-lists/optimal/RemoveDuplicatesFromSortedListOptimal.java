// Time: O(n)  Space: O(1)
// Optimal: Single pointer; skip duplicate nodes in-place without extra memory.
class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

public class RemoveDuplicatesFromSortedListOptimal {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;
        while (curr != null && curr.next != null) {
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next; // skip duplicate
            } else {
                curr = curr.next;
            }
        }
        return head;
    }
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(1); head.next.next = new ListNode(2);
        ListNode res = new RemoveDuplicatesFromSortedListOptimal().deleteDuplicates(head);
        while (res != null) { System.out.print(res.val + " "); res = res.next; } // 1 2
    }
}
