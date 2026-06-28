// Time: O(n^2)  Space: O(n)
// Brute Force: Collect all values via inorder; compare every pair — O(n^2).
import java.util.ArrayList;
import java.util.List;
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

public class MinimumAbsoluteDifferenceInBSTBrute {
    public int getMinimumDifference(TreeNode root) {
        List<Integer> vals = new ArrayList<>();
        inorder(root, vals);
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < vals.size(); i++)
            for (int j = i + 1; j < vals.size(); j++)
                min = Math.min(min, Math.abs(vals.get(i) - vals.get(j)));
        return min;
    }
    private void inorder(TreeNode node, List<Integer> vals) {
        if (node == null) return;
        inorder(node.left, vals); vals.add(node.val); inorder(node.right, vals);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2); root.right = new TreeNode(6);
        root.left.left = new TreeNode(1); root.left.right = new TreeNode(3);
        System.out.println(new MinimumAbsoluteDifferenceInBSTBrute().getMinimumDifference(root)); // 1
    }
}
