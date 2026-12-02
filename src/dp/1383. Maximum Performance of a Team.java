// TC: O(n log n + n log k)
// SC: O(n + k)
class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int MOD = 1_000_000_007;

        // Store engineers as {efficiency, speed}
        int[][] engineers = new int[n][2];

        for (int i = 0; i < n; i++) {
            engineers[i][0] = efficiency[i];
            engineers[i][1] = speed[i];
        }

        // Process engineers from highest efficiency to lowest.
        Arrays.sort(engineers, (a, b) -> Integer.compare(b[0], a[0]));

        // Min-heap containing the speeds selected for the team.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        long speedSum = 0;
        long maxPerformance = 0;

        for (int[] engineer : engineers) {
            int eff = engineer[0];
            int spd = engineer[1];

            // Add current engineer.
            minHeap.offer(spd);
            speedSum += spd;

            // Keep at most k engineers.
            if (minHeap.size() > k) {
                speedSum -= minHeap.poll();
            }

            // Since engineers are processed in decreasing efficiency,
            // 'eff' is the minimum efficiency of the current team.
            long performance = speedSum * eff;

            maxPerformance = Math.max(maxPerformance, performance);
        }

        return (int) (maxPerformance % MOD);
    }
}