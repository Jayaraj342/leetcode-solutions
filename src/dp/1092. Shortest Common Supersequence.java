class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int m = str1.length(), n = str2.length();
        int[][] dp = new int[m + 1][n + 1];

        // dp[i][j] = length of LCS of str1[i..] and str2[j..]
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (str1.charAt(i) == str2.charAt(j)) {
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    dp[i][j] = Math.max(
                            dp[i + 1][j],
                            dp[i][j + 1]
                    );
                }
            }
        }

        // Reconstruct the shortest common supersequence.
        StringBuilder res = new StringBuilder();
        int i = 0, j = 0;

        while (i < m && j < n) {
            if (str1.charAt(i) == str2.charAt(j)) {
                res.append(str1.charAt(i));
                i++;
                j++;
            } else if (dp[i + 1][j] >= dp[i][j + 1]) {
                // Include the character from str1.
                res.append(str1.charAt(i++));
            } else {
                // Include the character from str2.
                res.append(str2.charAt(j++));
            }
        }

        // Append remaining characters.
        res.append(str1.substring(i));
        res.append(str2.substring(j));

        return res.toString();
    }
}

// memory issues
class Solution {
    String[][] memo;

    public String shortestCommonSupersequence(String str1, String str2) {
        memo = new String[str1.length()][str2.length()];
        return dfs(str1, str2, 0, 0);
    }

    private String dfs(String text1, String text2, int i, int j) {
        if (i == text1.length()) {
            return text2.substring(j);
        }
        if (j == text2.length()) {
            return text1.substring(i);
        }

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        String res;
        if (text1.charAt(i) == text2.charAt(j)) {
            res = text1.charAt(i) + dfs(text1, text2, i + 1, j + 1);
        } else {
            String res1 = text1.charAt(i) + dfs(text1, text2, i + 1, j);
            String res2 = text2.charAt(j) + dfs(text1, text2, i, j + 1);

            if (res1.length() > res2.length()) {
                res = res2; // shorter one instead of longer
            } else {
                res = res1;
            }
        }
        memo[i][j] = res;
        return res;
    }
}