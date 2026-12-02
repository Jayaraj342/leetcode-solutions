// TC : O(m * n * k), SC : O(n * k)
class Solution {
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        int n = piles.size();

        // dp[i][j] = maximum value using first i piles
        //            and taking exactly j coins
        int[][] dp = new int[n + 1][k + 1];

        for (int i = 1; i <= n; i++) {
            List<Integer> pile = piles.get(i - 1);
            int m = pile.size();

            // Take 0 coins from current pile
            for (int j = 0; j <= k; j++) {
                dp[i][j] = dp[i - 1][j];

                int sum = 0;

                // Take x coins from current pile
                for (int x = 1; x <= Math.min(j, m); x++) {
                    sum += pile.get(x - 1);

                    dp[i][j] = Math.max(
                            dp[i][j],
                            sum + dp[i - 1][j - x]
                    );
                }
            }
        }

        return dp[n][k];
    }
}

// TC : O(m * n * k), SC : O(m + n * k)
class Solution {
    int n;
    int[][] memo;

    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        n = piles.size();
        memo = new int[n][k + 1];
        return dfs(piles, 0, k);
    }

    private int dfs(List<List<Integer>> piles, int currPile, int coins) {
        if (currPile == n) {
            return 0;
        }
        if (memo[currPile][coins] != 0) {
            return memo[currPile][coins];
        }

        int m = piles.get(currPile).size(), sum = 0;
        int max = dfs(piles, currPile + 1, coins);
        for (int i = 0; i < Math.min(coins, m); i++) {
            sum += piles.get(currPile).get(i);
            max = Math.max(max, sum + dfs(piles, currPile + 1, coins - i - 1));
        }

        memo[currPile][coins] = max;
        return max;
    }
}