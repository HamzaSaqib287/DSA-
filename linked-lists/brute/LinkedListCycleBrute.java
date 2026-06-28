// Time: O(n)  Space: O(n)
// Brute Force: Store every visited node in a HashSet; cycle detected if node seen twice.
import java.util.HashSet;
class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

public class LinkedListCycleBrute {
    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> visited = new HashSet<>();
        ListNode curr = head;
        while (curr != null) {
            if (!visited.add(curr)) return true; // seen before
            curr = curr.next;
        }
        return false;
    }
    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        ListNode n1 = new ListNode(2); ListNode n2 = new ListNode(0); ListNode n3 = new ListNode(-4);
        head.next = n1; n1.next = n2; n2.next = n3; n3.next = n1; // cycle
        System.out.println(new LinkedListCycleBrute().hasCycle(head)); // true
    }
}
