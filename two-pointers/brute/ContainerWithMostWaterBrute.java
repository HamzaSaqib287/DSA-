// Time: O(n^2)  Space: O(1)
// Brute Force: Try every pair of vertical lines and compute water trapped.
public class ContainerWithMostWaterBrute {
    public int maxArea(int[] height) {
        int max = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int area = Math.min(height[i], height[j]) * (j - i);
                max = Math.max(max, area);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        ContainerWithMostWaterBrute sol = new ContainerWithMostWaterBrute();
        System.out.println(sol.maxArea(new int[]{1,8,6,2,5,4,8,3,7})); // 49
    }
}
