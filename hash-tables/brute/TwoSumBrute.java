// Time: O(n^2)  Space: O(1)
// Brute Force: Check every pair of indices to find the two numbers that sum to target.
public class TwoSumBrute {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) return new int[]{i, j};
            }
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        TwoSumBrute sol = new TwoSumBrute();
        int[] res = sol.twoSum(new int[]{2,7,11,15}, 9);
        System.out.println(res[0] + ", " + res[1]); // 0, 1
    }
}
