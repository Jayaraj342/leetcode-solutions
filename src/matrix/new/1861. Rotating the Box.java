// https://leetcode.com/problems/rotating-the-box

class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int m = boxGrid.length, n = boxGrid[0].length;

        char[][] res = new char[n][m];

        // Initialize result with empty cells
        for (char[] row : res) {
            Arrays.fill(row, '.');
        }

        // Process each row independently
        for (int r = 0; r < m; r++) {
            int write = n - 1;
            int destCol = m - 1 - r;

            // Traverse from right to left
            for (int c = n - 1; c >= 0; c--) {

                if (boxGrid[r][c] == '*') {
                    // Place wall at its rotated position
                    res[c][destCol] = '*';

                    // Stones cannot cross the wall
                    write = c - 1;

                } else if (boxGrid[r][c] == '#') {
                    // Place stone at the lowest available position
                    res[write][destCol] = '#';
                    write--;
                }
            }
        }

        return res;
    }
}
