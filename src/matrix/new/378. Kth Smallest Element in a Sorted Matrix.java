// https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix

class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;

        // {value, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0])
        );

        // Add the first element of every row
        for (int i = 0; i < n; i++) {
            pq.add(new int[]{matrix[i][0], i, 0});
        }

        // Extract the smallest element K times
        while (k-- > 1) {
            int[] curr = pq.remove();

            int row = curr[1];
            int col = curr[2];

            if (col + 1 < n) {
                pq.add(new int[]{
                        matrix[row][col + 1], row, col + 1
                });
            }
        }

        return pq.remove()[0];
    }
}