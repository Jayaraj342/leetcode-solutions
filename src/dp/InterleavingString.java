// Space : O(m * n) for memo O(m + n) for stack can be ignored
class Solution {
    Boolean[][] memo;

    public boolean isInterleave(String s1, String s2, String s3) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (n1 + n2 != s3.length()) {
            return false;
        }

        memo = new Boolean[n1 + 1][n2 + 1];
        return dfs(s1, s2, s3, 0, 0);
    }

    private boolean dfs(String s1, String s2, String s3, int i, int j) {
        if (i == s1.length() && j == s2.length()) {
            return true;
        }

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        int k = i + j;
        boolean result = false;

        // Take character from s1
        if (i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            result = dfs(s1, s2, s3, i + 1, j);
        }

        // Take character from s2
        if (!result && j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            result = dfs(s1, s2, s3, i, j + 1);
        }

        return memo[i][j] = result;
    }
}

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (n1 + n2 != s3.length()) {
            return false;
        }

        boolean[][] dp = new boolean[n1 + 1][n2 + 1];
        dp[0][0] = true;

        // Use only s1
        for (int i = 1; i <= n1; i++) {
            dp[i][0] = dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i - 1);
        }

        // Use only s2
        for (int j = 1; j <= n2; j++) {
            dp[0][j] = dp[0][j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }

        // Use either s1 or s2
        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                int k = i + j - 1;

                boolean fromS1 = dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(k);
                boolean fromS2 = dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(k);

                dp[i][j] = fromS1 || fromS2;
            }
        }

        return dp[n1][n2];
    }
}