// Time: O(n)  Space: O(h)
// Optimal: Inorder traversal with a prev pointer; min diff is always between adjacent nodes in BST.
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class MinimumAbsoluteDifferenceInBSTOptimal {
    private int minDiff = Integer.MAX_VALUE;
    private Integer prev = null;
    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return minDiff;
    }
    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        if (prev != null) minDiff = Math.min(minDiff, node.val - prev);
        prev = node.val;
        inorder(node.right);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2); root.right = new TreeNode(6);
        root.left.left = new TreeNode(1); root.left.right = new TreeNode(3);
        System.out.println(new MinimumAbsoluteDifferenceInBSTOptimal().getMinimumDifference(root)); // 1
    }
}
