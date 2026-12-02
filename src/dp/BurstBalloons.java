// n^2, n^2
class Solution {
    int[][] memo;

    public int maxCoins(int[] nums) {
        int n = nums.length;

        // Remove zeroes because bursting a zero-value balloon never
        // contributes coins and can be ignored.
        int[] balloons = new int[n + 2];
        int size = 1;

        for (int num : nums) {
            if (num > 0) {
                balloons[size++] = num;
            }
        }

        // Virtual balloons at both ends.
        balloons[0] = 1;
        balloons[size] = 1;

        memo = new int[size + 1][size + 1];

        return dfs(balloons, 0, size);
    }

    private int dfs(int[] balloons, int left, int right) {
        // No balloon exists between left and right.
        if (right - left <= 1) {
            return 0;
        }

        if (memo[left][right] != 0) {
            return memo[left][right];
        }

        int maxCoins = 0;

        // Try every balloon as the LAST balloon to burst
        // between left and right.
        for (int last = left + 1; last < right; last++) {
            int coins = balloons[left] * balloons[last] * balloons[right]
                    + dfs(balloons, left, last)
                    + dfs(balloons, last, right);

            maxCoins = Math.max(maxCoins, coins);
        }

        return memo[left][right] = maxCoins;
    }
}

// not this
class Solution {
    int max = 0;

    public int maxCoins(int[] nums) {
        backtrack(nums, new HashSet<>(), 0);
        return max;
    }

    private void backtrack(int[] nums, Set<Integer> used, int product) {
        if (used.size() == nums.length) {
            max = Math.max(max, product);
        } else {
            for (int i = 0; i < nums.length; i++) {
                if (!used.contains(i)) {
                    used.add(i);
                    backtrack(nums, used, product + neighborProduct(used, i, nums));
                    used.remove(i);
                }
            }
        }
    }

    private int neighborProduct(Set<Integer> used, int i, int[] nums) {
        return getPrev(nums, i - 1, used) * nums[i] * getNext(nums, i + 1, used);
    }

    private int getNext(int[] nums, int i, Set<Integer> used) {
        if (i == nums.length) {
            return 1;
        }
        if (used.contains(i)) {
            return getNext(nums, i + 1, used);
        }
        return nums[i];
    }

    private int getPrev(int[] nums, int i, Set<Integer> used) {
        if (i < 0) {
            return 1;
        }
        if (used.contains(i)) {
            return getPrev(nums, i - 1, used);
        }
        return nums[i];
    }
}
