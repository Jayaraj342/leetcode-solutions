class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if (n == 0) return 0;

        int[][] dp = new int[3][n]; // dp[k][i] = max profit up to day i with at most k transactions
        for (int k = 1; k <= 2; k++) {
            int bestBuy = -prices[0]; // best value of (dp[k-1][i-1] - prices[i])
            for (int i = 1; i < n; i++) {
                // either do nothing or sell today
                dp[k][i] = Math.max(dp[k][i - 1], prices[i] + bestBuy);
                // update Best Buy for future
                bestBuy = Math.max(bestBuy, dp[k - 1][i - 1] - prices[i]);
            }
        }

        return dp[2][n - 1];
    }
}

public class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }

        // buy1: max balance after the 1st buy (minimized effective cost)
        // sell1: max balance after the 1st sell (max profit from 1st trade)
        // buy2: max balance after the 2nd buy (reinvesting profits from 1st trade)
        // sell2: max balance after the 2nd sell (final maximum profit)
        int buy1 = Integer.MIN_VALUE;
        int sell1 = 0;
        int buy2 = Integer.MIN_VALUE;
        int sell2 = 0;

        for (int price : prices) {
            // Either keep previous state or buy at current price
            buy1 = Math.max(buy1, -price);
            // Either keep previous state or sell at current price
            sell1 = Math.max(sell1, buy1 + price);
            // Either keep previous state or buy 2nd stock using profit from sell1
            buy2 = Math.max(buy2, sell1 - price);
            // Either keep previous state or sell 2nd stock
            sell2 = Math.max(sell2, buy2 + price);
        }

        return sell2;
    }
}