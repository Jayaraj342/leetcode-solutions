// n^2, n
class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;

        // dp[i]: diff -> number of arithmetic subsequences
        // of length >= 2 ending at index i with this difference.
        Map<Long, Integer>[] dp = new Map[n];

        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
        }

        int res = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                long diff = (long) nums[i] - nums[j];

                int count = dp[j].getOrDefault(diff, 0);

                // Extend all sequences ending at j.
                // Also create the new 2-element sequence (j, i).
                dp[i].put(diff, dp[i].getOrDefault(diff, 0) + count + 1);

                // Only sequences of length >= 3 count as arithmetic slices.
                res += count;
            }
        }

        return res;
    }
}