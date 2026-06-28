// Time: O(n log n)  Space: O(n)
// Brute Force: Collect all node values, sort them, rebuild a new list.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

public class MergeTwoSortedListsBrute {
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        List<Integer> vals = new ArrayList<>();
        while (l1 != null) { vals.add(l1.val); l1 = l1.next; }
        while (l2 != null) { vals.add(l2.val); l2 = l2.next; }
        Collections.sort(vals);
        ListNode dummy = new ListNode(0), curr = dummy;
        for (int v : vals) { curr.next = new ListNode(v); curr = curr.next; }
        return dummy.next;
    }
    public static void main(String[] args) {
        ListNode l1 = new ListNode(1); l1.next = new ListNode(2); l1.next.next = new ListNode(4);
        ListNode l2 = new ListNode(1); l2.next = new ListNode(3); l2.next.next = new ListNode(4);
        ListNode r = new MergeTwoSortedListsBrute().mergeTwoLists(l1, l2);
        while (r != null) { System.out.print(r.val + " "); r = r.next; } // 1 1 2 3 4 4
    }
}
