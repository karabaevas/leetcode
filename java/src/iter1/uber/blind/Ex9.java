package iter1.uber.blind;

//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
public class Ex9 {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int profit = 0;
        for (int price : prices) {
            min = Math.min(price, min);
            profit = Math.max(profit, price - min);
        }

        return profit;
    }
}
