// Time: O(n)  Space: O(h)  [h = tree height, recursive stack]
// Optimal: Recursive DFS — elegant post-order swap, O(h) stack space.
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class InvertBinaryTreeOptimal {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode left  = invertTree(root.left);   // recursively invert
        TreeNode right = invertTree(root.right);
        root.left  = right;                       // swap
        root.right = left;
        return root;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2); root.right = new TreeNode(7);
        new InvertBinaryTreeOptimal().invertTree(root);
        System.out.println(root.left.val + " " + root.right.val); // 7 2
    }
}
