// Time: O(n)  Space: O(1)
// Optimal: Two pointers — always move the shorter side inward to maximize area.
public class ContainerWithMostWaterOptimal {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, max = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            max = Math.max(max, area);
            // moving the taller side can never increase area; move the shorter
            if (height[left] < height[right]) left++;
            else right--;
        }
        return max;
    }
    public static void main(String[] args) {
        ContainerWithMostWaterOptimal sol = new ContainerWithMostWaterOptimal();
        System.out.println(sol.maxArea(new int[]{1,8,6,2,5,4,8,3,7})); // 49
    }
}
