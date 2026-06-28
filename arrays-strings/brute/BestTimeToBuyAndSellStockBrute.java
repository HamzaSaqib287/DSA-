// Time: O(n^2)  Space: O(1)
// Brute Force: Try every pair (buy day i, sell day j > i) and track max profit.
public class BestTimeToBuyAndSellStockBrute {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];
                if (profit > maxProfit) maxProfit = profit;
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        BestTimeToBuyAndSellStockBrute sol = new BestTimeToBuyAndSellStockBrute();
        System.out.println(sol.maxProfit(new int[]{7,1,5,3,6,4})); // 5
        System.out.println(sol.maxProfit(new int[]{7,6,4,3,1}));   // 0
    }
}
