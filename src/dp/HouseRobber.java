class Solution {
    Integer[] memo;

    public int rob(int[] nums) {
        memo = new Integer[nums.length];
        return dfs(nums, 0);
    }

    private int dfs(int[] nums, int start) {
        if (start >= nums.length) {
            return 0;
        }
        if (memo[start] != null) {
            return memo[start];
        }

        memo[start] = Math.max(nums[start] + dfs(nums, start + 2), dfs(nums, start + 1));
        return memo[start];
    }
}

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        // dp[i] = maximum money that can be robbed starting from house i
        // dp[i + 1] = skip the current house
        // dp[i + 2] = rob the current house, so the next house must be skipped
        int[] dp = new int[n + 2];

        for (int i = n - 1; i >= 0; i--) {
            int robCurrent = nums[i] + dp[i + 2];
            int skipCurrent = dp[i + 1];

            // Choose the better option: rob or skip the current house
            dp[i] = Math.max(robCurrent, skipCurrent);
        }

        return dp[0];
    }
}

class Solution {
    public int rob(int[] nums) {
        int rob1 = 0;
        int rob2 = 0;
        // [rob1, rob2, n, n+1...]
        for (int n : nums) {
            int temp = Math.max(n + rob1, rob2);
            rob1 = rob2;
            rob2 = temp;
        }

        return rob2;
    }
}

// House Robber 11
class Solution {
    Integer[] memo;

    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) {
            return nums[0];
        }
        memo = new Integer[n];
        int withLast = dfs(nums, 1, n);
        
        memo = new Integer[n];
        int withFirst = dfs(nums, 0, n - 1);
        
        return Math.max(withLast, withFirst);
    }

    private int dfs(int[] nums, int start, int n) {
        if (start >= n) {
            return 0;
        }
        if (memo[start] != null) {
            return memo[start];
        }

        memo[start] = Math.max(nums[start] + dfs(nums, start + 2, n), dfs(nums, start + 1, n));
        return memo[start];
    }
}
