// n.log(n), n
// O(α(N)) - inverse Ackermann function (if union by rank/size is used)
class Solution {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Person 0 and firstPerson know the secret initially.
        parent[firstPerson] = 0;

        // Process meetings in chronological order.
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[2]));// [u, v, time]

        int i = 0;

        while (i < meetings.length) {
            int time = meetings[i][2];
            int j = i;

            // Union everyone who meets at the same time.
            while (j < meetings.length && meetings[j][2] == time) {
                union(meetings[j][0], meetings[j][1], parent);
                j++;
            }

            // Only people connected to person 0 should keep their connection.
            // Everyone else must be reset because they cannot carry the
            // secret to a future meeting.
            for (int k = i; k < j; k++) {
                int u = meetings[k][0];
                int v = meetings[k][1];

                if (find(u, parent) != 0) {
                    parent[u] = u;
                }

                if (find(v, parent) != 0) {
                    parent[v] = v;
                }
            }

            i = j;
        }

        List<Integer> result = new ArrayList<>();

        for (int person = 0; person < n; person++) {
            if (find(person, parent) == 0) {
                result.add(person);
            }
        }

        return result;
    }

    private void union(int u, int v, int[] parent) {
        int uRoot = find(u, parent);
        int vRoot = find(v, parent);

        if (uRoot == vRoot) {
            return;
        }

        // Keep the smaller root as the parent.
        if (uRoot < vRoot) {
            parent[vRoot] = uRoot;
        } else {
            parent[uRoot] = vRoot;
        }
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }

        return parent[x];
    }
}

// m.log(m), m
class Solution {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        // time -> graph of people meeting at that time
        Map<Integer, Map<Integer, List<Integer>>> timeToGraph = new TreeMap<>();

        // Build time-based graphs
        for (int[] meeting : meetings) {
            int u = meeting[0], v = meeting[1], time = meeting[2];
            Map<Integer, List<Integer>> graph = timeToGraph.computeIfAbsent(time, k -> new HashMap<>());
            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            graph.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        Set<Integer> secretHolders = new HashSet<>();
        secretHolders.add(0);
        secretHolders.add(firstPerson);

        for (Map<Integer, List<Integer>> graph : timeToGraph.values()) {
            Set<Integer> visited = new HashSet<>();

            // Try to propagate secret only from known secret holders
            for (int person : graph.keySet()) {
                if (secretHolders.contains(person) && !visited.contains(person)) {
                    dfs(graph, person, secretHolders, visited);
                }
            }
        }

        return new ArrayList<>(secretHolders);
    }

    private void dfs(Map<Integer, List<Integer>> graph, int person, Set<Integer> secretHolders, Set<Integer> visited) {
        visited.add(person);
        secretHolders.add(person);
        for (int neighbor : graph.getOrDefault(person, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfs(graph, neighbor, secretHolders, visited);
            }
        }
    }
}
