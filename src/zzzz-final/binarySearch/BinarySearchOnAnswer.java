// [-10, -3, 0, 7, 11] * [-7, -1, 0, 3, 6]
class Solution {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long lo = -10_000_000_000L;
        long hi = 10_000_000_000L;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;

            if (countLessEqual(nums1, nums2, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private long countLessEqual(int[] nums1, int[] nums2, long x) {
        long count = 0;

        for (long a : nums1) {
            if (a > 0) {
                // a * b <= x  =>  b <= x / a
                long target = Math.floorDiv(x, a);
                count += upperBound(nums2, target);
            } else if (a < 0) {
                // a * b <= x  =>  b >= ceil(x / a)
                long target = Math.ceilDiv(x, a);
                count += nums2.length - lowerBound(nums2, target);
            } else {
                // 0 <= x
                if (x >= 0) {
                    count += nums2.length;
                }
            }
        }

        return count;
    }

    private int lowerBound(int[] nums, long target) {
        int lo = 0, hi = nums.length;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] >= target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private int upperBound(int[] nums, long target) {
        int lo = 0, hi = nums.length;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] <= target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return lo;
    }
}