// Time: O(n)  Space: O(1)
// Optimal: Same O(n) pass — cleaner tie-break using single condition.
public class FindClosestNumberToZeroOptimal {
    public int findClosestNumber(int[] nums) {
        int closest = Integer.MAX_VALUE;
        for (int n : nums) {
            if (Math.abs(n) < Math.abs(closest) ||
               (Math.abs(n) == Math.abs(closest) && n > closest)) {
                closest = n;
            }
        }
        return closest;
    }
    public static void main(String[] args) {
        FindClosestNumberToZeroOptimal sol = new FindClosestNumberToZeroOptimal();
        System.out.println(sol.findClosestNumber(new int[]{-4,-2,1,4,8})); // 1
        System.out.println(sol.findClosestNumber(new int[]{2,-1,1}));       // 1
    }
}
