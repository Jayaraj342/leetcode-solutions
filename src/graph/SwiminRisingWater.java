// n^2 * log(n^2), n^2 (Dijkstra's)
class Solution {
    int[][] DIRS = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0}
    };

    public int swimInWater(int[][] grid) {
        int n = grid.length;

        // [time, row, col]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
                Comparator.comparingInt(a -> a[0])
        );

        boolean[][] visited = new boolean[n][n];
        minHeap.add(new int[]{grid[0][0], 0, 0});

        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.remove();

            int time = curr[0], row = curr[1], col = curr[2];

            if (visited[row][col]) {
                continue;
            }
            visited[row][col] = true;

            if (row == n - 1 && col == n - 1) {
                return time;
            }

            for (int[] dir : DIRS) {
                int nextRow = row + dir[0];
                int nextCol = col + dir[1];

                if (nextRow < 0 || nextRow >= n || nextCol < 0 || nextCol >= n ||
                        visited[nextRow][nextCol]) {
                    continue;
                }

                int nextTime = Math.max(time, grid[nextRow][nextCol]);
                minHeap.add(new int[]{nextTime, nextRow, nextCol});
            }
        }

        return -1;
    }
}