// O(n)
class Solution {
    public int countGoodStrings(int low, int high, int zero, int one) {
        int res = 0, MOD = 1000_000_007;
        int[] dp = new int[high + 1];
        dp[0] = 1;
        for (int i = 1; i <= high; i++) {
            if (i >= zero) {
                dp[i] = (dp[i] + dp[i - zero]) % MOD;
            }
            if (i >= one) {
                dp[i] = (dp[i] + dp[i - one]) % MOD;
            }
            if (i >= low) {
                res = (res + dp[i]) % MOD;
            }
        }

        return res;
    }
}

// O(n)
class Solution {
    static final int MOD = 1_000_000_007;

    int low, high, zero, one;
    Map<Integer, Integer> memo;

    public int countGoodStrings(int low, int high, int zero, int one) {
        this.low = low;
        this.high = high;
        this.zero = zero;
        this.one = one;

        memo = new HashMap<>();

        return dfs(0);
    }

    // Returns the number of good strings that can be formed
    // starting from a string of length 'length'.
    private int dfs(int length) {
        // Length exceeded the allowed maximum.
        if (length > high) {
            return 0;
        }

        if (memo.containsKey(length)) {
            return memo.get(length);
        }

        // The current string is good if its length is within [low, high].
        int count = length >= low ? 1 : 0;

        // Append 'zero' zeros or 'one' ones.
        count += dfs(length + zero);
        count += dfs(length + one);

        count %= MOD;

        memo.put(length, count);

        return count;
    }
}