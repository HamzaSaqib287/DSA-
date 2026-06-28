// Time: O(n)  Space: O(n)
// Brute Force: Collect all unique values, rebuild a new linked list.
import java.util.ArrayList;
import java.util.List;
class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

public class RemoveDuplicatesFromSortedListBrute {
    public ListNode deleteDuplicates(ListNode head) {
        List<Integer> vals = new ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            if (vals.isEmpty() || vals.get(vals.size()-1) != curr.val) vals.add(curr.val);
            curr = curr.next;
        }
        ListNode dummy = new ListNode(0), node = dummy;
        for (int v : vals) { node.next = new ListNode(v); node = node.next; }
        return dummy.next;
    }
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(1); head.next.next = new ListNode(2);
        ListNode res = new RemoveDuplicatesFromSortedListBrute().deleteDuplicates(head);
        while (res != null) { System.out.print(res.val + " "); res = res.next; } // 1 2
    }
}
