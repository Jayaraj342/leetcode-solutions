class Solution {
    int[][] dirs = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public int minBishopMoves(int[] source, int[] target) {
        int sx = source[0], sy = source[1];
        int tx = target[0], ty = target[1];

        // Bishops can only move on the same color.
        if ((sx + sy) % 2 != (tx + ty) % 2) {
            return -1;
        }

        Queue<Pair> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(new Pair(sx, sy, 0));
        visited.add(sx + "," + sy);

        while (!queue.isEmpty()) {
            Pair curr = queue.poll();

            if (curr.x == tx && curr.y == ty) {
                return curr.moves;
            }

            for (int[] dir : dirs) {
                int nx = curr.x + dir[0];
                int ny = curr.y + dir[1];

                // Explore every square reachable in this direction.
                while (nx >= 1 && nx <= 8 && ny >= 1 && ny <= 8) {
                    String key = nx + "," + ny;

                    if (!visited.contains(key)) {// Don't stop that diagonal visit
                        visited.add(key);
                        queue.add(new Pair(nx, ny, curr.moves + 1));
                    }

                    nx += dir[0];
                    ny += dir[1];
                }
            }
        }

        return -1;
    }

    static class Pair {
        int x, y, moves;

        Pair(int x, int y, int moves) {
            this.x = x;
            this.y = y;
            this.moves = moves;
        }
    }
}