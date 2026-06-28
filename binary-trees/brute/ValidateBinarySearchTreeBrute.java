// Time: O(n)  Space: O(n)
// Brute Force: Inorder traversal into a list; verify list is strictly increasing.
import java.util.ArrayList;
import java.util.List;
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class ValidateBinarySearchTreeBrute {
    public boolean isValidBST(TreeNode root) {
        List<Integer> vals = new ArrayList<>();
        inorder(root, vals);
        for (int i = 1; i < vals.size(); i++) {
            if (vals.get(i) <= vals.get(i - 1)) return false;
        }
        return true;
    }
    private void inorder(TreeNode node, List<Integer> vals) {
        if (node == null) return;
        inorder(node.left, vals);
        vals.add(node.val);
        inorder(node.right, vals);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1); root.right = new TreeNode(3);
        System.out.println(new ValidateBinarySearchTreeBrute().isValidBST(root)); // true
    }
}
