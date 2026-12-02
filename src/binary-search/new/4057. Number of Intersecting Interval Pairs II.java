// https://leetcode.com/problems/number-of-intersecting-interval-pairs-ii

class Solution {
    public long countIntersectingIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        long count = 0;

        for (int i = 0; i < intervals.length; i++) {
            int end = intervals[i][1];

            int lo = i + 1;
            int hi = intervals.length - 1;

            // Find first start > end
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;

                if (intervals[mid][0] <= end) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }

            // All intervals from i + 1 to hi intersect with interval i
            count += hi - i;
        }

        return count;
    }
}