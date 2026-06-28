// Time: O(n)  Space: O(n)  [BFS — iterative, uses queue space]
// Brute Force: Iterative BFS using a queue to process every node level by level.
import java.util.LinkedList;
import java.util.Queue;

class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class InvertBinaryTreeBrute {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            // swap children
            TreeNode tmp = node.left;
            node.left = node.right;
            node.right = tmp;
            if (node.left  != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        return root;
    }
    public static void main(String[] args) {
        //       4               4
        //      / \    =>       / \
        //     2   7           7   2
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2); root.right = new TreeNode(7);
        new InvertBinaryTreeBrute().invertTree(root);
        System.out.println(root.left.val + " " + root.right.val); // 7 2
    }
}
