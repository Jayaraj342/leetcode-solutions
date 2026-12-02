// https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps
// k^2, k^2
class Solution {
    private static final int MOD = 1_000_000_007;

    public int numberOfWays(int startPos, int endPos, int k) {
        int dist = Math.abs(endPos - startPos);
        if (dist > k || (k + dist) % 2 != 0) {
            return 0;
        }

        // Max possible distance from endPos during valid moves is k
        Integer[][] memo = new Integer[k + 1][k + 1];
        return solve(dist, k, memo);
    }

    private int solve(int dist, int stepsLeft, Integer[][] memo) {
        if (dist > stepsLeft) return 0;
        if (stepsLeft == 0) return dist == 0 ? 1 : 0;
        if (memo[dist][stepsLeft] != null) return memo[dist][stepsLeft];

        long ways = solve(Math.abs(dist - 1), stepsLeft - 1, memo)
                + solve(dist + 1, stepsLeft - 1, memo);

        return memo[dist][stepsLeft] = (int) (ways % MOD);
    }
}

// k, k
class Solution {
    private static final int MOD = 1_000_000_007;

    public int numberOfWays(int startPos, int endPos, int k) {
        int dist = Math.abs(endPos - startPos);
        if (dist > k || (k + dist) % 2 != 0) {
            return 0;
        }

        int rightSteps = (k + dist) / 2;
        return nCr(k, rightSteps);
    }

    private int nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        r = Math.min(r, n - r);

        long numerator = 1;
        long denominator = 1;

        for (int i = 0; i < r; i++) {
            numerator = (numerator * (n - i)) % MOD;
            denominator = (denominator * (i + 1)) % MOD;
        }

        return (int) ((numerator * modInverse(denominator)) % MOD);
    }

    private long modInverse(long base) {
        return modPow(base, MOD - 2);
    }

    private long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return result;
    }
}