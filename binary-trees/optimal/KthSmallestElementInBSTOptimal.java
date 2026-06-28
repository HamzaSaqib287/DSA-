// Time: O(k)  Space: O(h)
// Optimal: Iterative inorder with stack — stop as soon as k-th element is reached.
import java.util.Stack;
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class KthSmallestElementInBSTOptimal {
    public int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) { stack.push(curr); curr = curr.left; }
            curr = stack.pop();
            if (--k == 0) return curr.val; // found k-th smallest
            curr = curr.right;
        }
        return -1;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1); root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);
        System.out.println(new KthSmallestElementInBSTOptimal().kthSmallest(root, 1)); // 1
    }
}
