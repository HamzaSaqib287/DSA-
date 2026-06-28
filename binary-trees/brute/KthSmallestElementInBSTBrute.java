// Time: O(n)  Space: O(n)
// Brute Force: Collect all values via inorder traversal into a list, then index k-1.
import java.util.ArrayList;
import java.util.List;
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class KthSmallestElementInBSTBrute {
    private List<Integer> vals = new ArrayList<>();
    public int kthSmallest(TreeNode root, int k) {
        inorder(root);
        return vals.get(k - 1);
    }
    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        vals.add(node.val);
        inorder(node.right);
    }
    public static void main(String[] args) {
        //   3
        //  / \
        // 1   4
        //  \
        //   2
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1); root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);
        System.out.println(new KthSmallestElementInBSTBrute().kthSmallest(root, 1)); // 1
    }
}
