// https://leetcode.com/problems/course-schedule-ii
// V + E, V + E
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // Build adjacency list
        List<Integer>[] adj = new ArrayList[numCourses];

        for (int i = 0; i < numCourses; i++) {
            adj[i] = new ArrayList<>();
        }

        // Calculate indegree of each course
        int[] inDegree = new int[numCourses];

        for (int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];

            adj[prereq].add(course);
            inDegree[course]++;
        }

        // Add all courses with no prerequisites
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int[] res = new int[numCourses];
        int idx = 0;

        // Kahn's BFS topological sort
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            res[idx++] = curr;

            for (int nei : adj[curr]) {
                inDegree[nei]--;

                if (inDegree[nei] == 0) {
                    queue.offer(nei);
                }
            }
        }

        // If all courses are processed, return ordering.
        // Otherwise, a cycle exists.
        return idx == numCourses ? res : new int[0];
    }
}
