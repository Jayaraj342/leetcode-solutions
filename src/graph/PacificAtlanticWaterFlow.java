// 2 (m * n), m * n
class Solution {
    private static final int[][] DIRS = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        // Start DFS from cells touching each ocean.
        for (int r = 0; r < m; r++) {
            dfs(r, 0, pacific, heights);
            dfs(r, n - 1, atlantic, heights);
        }

        for (int c = 0; c < n; c++) {
            dfs(0, c, pacific, heights);
            dfs(m - 1, c, atlantic, heights);
        }

        List<List<Integer>> res = new ArrayList<>();

        // A cell can reach both oceans if it is reachable
        // from both ocean boundaries in reverse flow.
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    res.add(List.of(r, c));
                }
            }
        }

        return res;
    }

    private void dfs(int r, int c, boolean[][] visited, int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        if (r < 0 || r >= m || c < 0 || c >= n || visited[r][c]) {
            return;
        }

        visited[r][c] = true;

        for (int[] dir : DIRS) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            // Reverse the water flow:
            // We can move from current -> neighbor only if
            // neighbor is at least as high as current.
            if (nr >= 0 && nr < m && nc >= 0 && nc < n
                    && heights[nr][nc] >= heights[r][c]) {
                dfs(nr, nc, visited, heights);
            }
        }
    }
}