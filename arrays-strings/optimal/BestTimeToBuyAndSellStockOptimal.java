// Time: O(n)  Space: O(1)
// Optimal: Track running minimum price; compute profit at each step in one pass.
public class BestTimeToBuyAndSellStockOptimal {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;           // new cheapest buy day
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        BestTimeToBuyAndSellStockOptimal sol = new BestTimeToBuyAndSellStockOptimal();
        System.out.println(sol.maxProfit(new int[]{7,1,5,3,6,4})); // 5
        System.out.println(sol.maxProfit(new int[]{7,6,4,3,1}));   // 0
    }
}
