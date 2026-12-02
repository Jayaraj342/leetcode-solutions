// https://leetcode.com/problems/minimum-cost-path-with-at-most-k-turns
class Solution {
    public int minCost(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;

        // right = 0, down = 1, left = 2, up = 3
        // 4 = no previous direction
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        int[][][][] dist = new int[m][n][5][k + 1];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int d = 0; d < 5; d++) {
                    Arrays.fill(dist[i][j][d], Integer.MAX_VALUE);
                }
            }
        }

        // {cost, row, col, previous direction, turns used}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        dist[0][0][4][0] = grid[0][0];
        pq.offer(new int[]{grid[0][0], 0, 0, 4, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int cost = curr[0];
            int r = curr[1];
            int c = curr[2];
            int prevDir = curr[3];
            int turns = curr[4];

            if (r == m - 1 && c == n - 1) {
                return cost;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dirs[d][0];
                int nc = c + dirs[d][1];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                int nextTurns = turns;
                if (prevDir != 4 && prevDir != d) {
                    nextTurns++;
                }

                if (nextTurns > k) {
                    continue;
                }

                int nextCost = cost + grid[nr][nc];

                if (nextCost < dist[nr][nc][d][nextTurns]) {
                    dist[nr][nc][d][nextTurns] = nextCost;
                    pq.offer(new int[]{
                            nextCost, nr, nc, d, nextTurns
                    });
                }
            }
        }

        return -1;
    }
}
