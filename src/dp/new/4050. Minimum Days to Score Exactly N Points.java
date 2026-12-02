// https://leetcode.com/problems/minimum-days-to-score-exactly-n-points

class Solution {
    public int minDays(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for (int score = 1; score <= n; score++) {
            for (int k = 1; k * (k + 1) / 2 <= score; k++) {
                int points = k * (k + 1) / 2;
                int remaining = score - points;

                if (remaining == 0) {
                    // This is the only streak, so no skip is needed.
                    dp[score] = Math.min(dp[score], k);
                } else {
                    // Previous streak(s) + skip + current streak.
                    dp[score] = Math.min(dp[score], dp[remaining] + 1 + k);
                }
            }
        }

        return dp[n];
    }
}