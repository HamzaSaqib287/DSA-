// Time: O(n^2)  Space: O(h)
// Brute Force: For each node compute left_height + right_height — O(n) per node.
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class DiameterOfBinaryTreeBrute {
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        int leftH  = height(root.left);
        int rightH = height(root.right);
        int throughRoot = leftH + rightH;
        int leftDiam  = diameterOfBinaryTree(root.left);
        int rightDiam = diameterOfBinaryTree(root.right);
        return Math.max(throughRoot, Math.max(leftDiam, rightDiam));
    }
    private int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2); root.right = new TreeNode(3);
        root.left.left = new TreeNode(4); root.left.right = new TreeNode(5);
        System.out.println(new DiameterOfBinaryTreeBrute().diameterOfBinaryTree(root)); // 3
    }
}
