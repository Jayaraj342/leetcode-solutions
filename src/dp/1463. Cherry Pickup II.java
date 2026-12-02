// m * n^2, m * n
class Solution {
    int[] dirs = {-1, 0, 1};

    public int cherryPickup(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // dp[c1][c2] = max cherries collected from the next row
        // when Robot1 is at c1 and Robot2 is at c2.
        int[][] dp = new int[cols][cols];

        // Process rows from bottom to top.
        for (int row = rows - 1; row >= 0; row--) {
            int[][] next = new int[cols][cols];

            for (int c1 = 0; c1 < cols; c1++) {
                for (int c2 = c1 + 1; c2 < cols; c2++) {

                    int cherries = grid[row][c1] + grid[row][c2];

                    for (int d1 : dirs) {
                        for (int d2 : dirs) {
                            int nc1 = c1 + d1;
                            int nc2 = c2 + d2;

                            // Both robots must stay inside the grid
                            // and cannot occupy the same column.
                            if (nc1 < 0 || nc2 >= cols || nc1 >= nc2) {
                                continue;
                            }

                            next[c1][c2] = Math.max(
                                    next[c1][c2],
                                    cherries + dp[nc1][nc2]
                            );
                        }
                    }
                }
            }

            dp = next;
        }

        return dp[0][cols - 1];
    }
}

// m * n^2, m * n^2
class Solution {
    int m, n;
    int[] dir;
    Integer[][][] memo;

    public int cherryPickup(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        dir = new int[] {1, 0, -1};
        memo = new Integer[m][n][n];

        return dfs(grid, 0, n - 1, 0);
    }

    private int dfs(int[][] grid, int c1, int c2, int r) {
        if (c1 == c2 || Math.min(c1, c2) == -1 || Math.max(c1, c2) == n || r == m) {
            return 0;
        }
        if (memo[r][c1][c2] != null) {
            return memo[r][c1][c2];
        }

        int res = 0;
        for (int i : dir) {
            for (int j : dir) {
                res = Math.max(res, grid[r][c1] + grid[r][c2] + dfs(grid, c1 + i, c2 + j, r + 1));
            }
        }

        memo[r][c1][c2] = res;
        return res;
    }
}