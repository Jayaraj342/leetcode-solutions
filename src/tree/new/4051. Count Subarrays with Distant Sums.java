// https://leetcode.com/problems/count-subarrays-with-distant-sums
class BIT {
    int[] tree;

    BIT(int n) {
        tree = new int[n + 1];
    }

    void add(int i) {
        while (i < tree.length) {
            tree[i]++;
            i += i & -i;
        }
    }

    int query(int i) {
        int sum = 0;

        while (i > 0) {
            sum += tree[i];
            i -= i & -i;
        }

        return sum;
    }
}

class Solution {

    // First index where arr[index] >= target
    private int lowerBound(long[] arr, int n, long target) {
        int left = 0;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    public long distantSubarrays(int[] nums, int goal, int k) {
        int n = nums.length;

        // |sum - goal| >= 0 is true for every subarray.
        if (k == 0) {
            return (long) n * (n + 1) / 2;
        }

        // Prefix sums
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        // Coordinate compression
        long[] sorted = prefix.clone();
        Arrays.sort(sorted);

        int m = 0;

        for (long x : sorted) {
            if (m == 0 || sorted[m - 1] != x) {
                sorted[m++] = x;
            }
        }

        BIT bit = new BIT(m);

        long answer = 0;
        int total = 0;

        long low = (long) goal - k;
        long high = (long) goal + k;

        for (long curr : prefix) {

            /*
             * subarray sum = curr - prev
             *
             * We need:
             *
             * |sum - goal| >= k
             *
             * => sum <= goal - k
             * OR
             *    sum >= goal + k
             */

            // curr - prev >= high
            // prev <= curr - high
            //
            // Count previous prefix sums <= curr - high.
            int countLessOrEqual =
                    lowerBound(sorted, m, curr - high + 1);

            answer += bit.query(countLessOrEqual);

            // curr - prev <= low
            // prev >= curr - low
            //
            // Count previous prefix sums >= curr - low.
            int firstGreaterOrEqual =
                    lowerBound(sorted, m, curr - low);

            answer += total - bit.query(firstGreaterOrEqual);

            // Insert current prefix sum
            int index = lowerBound(sorted, m, curr) + 1;
            bit.add(index);

            total++;
        }

        return answer;
    }
}