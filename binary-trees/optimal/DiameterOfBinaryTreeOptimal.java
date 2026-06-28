// Time: O(n)  Space: O(h)
// Optimal: Single DFS pass; update global diameter while computing heights.
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class DiameterOfBinaryTreeOptimal {
    private int maxDiam = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return maxDiam;
    }
    private int dfs(TreeNode node) {
        if (node == null) return 0;
        int left  = dfs(node.left);
        int right = dfs(node.right);
        maxDiam = Math.max(maxDiam, left + right); // update global max
        return 1 + Math.max(left, right);           // return height
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2); root.right = new TreeNode(3);
        root.left.left = new TreeNode(4); root.left.right = new TreeNode(5);
        System.out.println(new DiameterOfBinaryTreeOptimal().diameterOfBinaryTree(root)); // 3
    }
}
