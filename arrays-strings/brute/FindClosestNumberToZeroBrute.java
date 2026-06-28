// Time: O(n)  Space: O(1)
// Brute Force: Linear scan, track minimum absolute value, handle positive tie-break.
public class FindClosestNumberToZeroBrute {
    public int findClosestNumber(int[] nums) {
        int closest = nums[0];
        for (int n : nums) {
            if (Math.abs(n) < Math.abs(closest)) {
                closest = n;
            } else if (Math.abs(n) == Math.abs(closest) && n > closest) {
                closest = n; // prefer positive on tie
            }
        }
        return closest;
    }
    public static void main(String[] args) {
        FindClosestNumberToZeroBrute sol = new FindClosestNumberToZeroBrute();
        System.out.println(sol.findClosestNumber(new int[]{-4,-2,1,4,8})); // 1
        System.out.println(sol.findClosestNumber(new int[]{2,-1,1}));       // 1
    }
}
