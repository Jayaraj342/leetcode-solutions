// https://leetcode.com/problems/lexicographically-largest-power-array

class Solution {
    int[] res;
    boolean[] done;

    public int[] largestPower(int[] arr) {
        res = new int[15];
        done = new boolean[15];

        List<Integer> nums = new ArrayList<>(arr.length);
        for (int num : arr) {
            nums.add(num);
        }

        dfs(nums, 14);
        return res;
    }

    private void dfs(List<Integer> nums, int bit) {
        if (bit < 0) return;

        if (done[bit]) {
            dfs(nums, bit - 1);
            return;
        }

        List<Integer> ones = new ArrayList<>();
        List<Integer> zeros = new ArrayList<>();

        for (int num : nums) {
            if ((num & (1 << bit)) != 0) {
                ones.add(num);
            } else {
                zeros.add(num);
            }
        }

        // Numbers having this bit set contribute to the answer.
        if (!ones.isEmpty()) {
            res[14 - bit] += ones.size();
            dfs(ones, bit - 1);
        }

        // If there are numbers without this bit, continue with that group.
        if (!zeros.isEmpty()) {
            done[bit] = true;
            dfs(zeros, bit - 1);
        }
    }
}