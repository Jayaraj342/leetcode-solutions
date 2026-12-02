// https://leetcode.com/problems/count-shadow-pairs-i

class Solution {
    public long shadowPairs(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        Map<Integer, Integer> freq = new HashMap<>();

        long pairs = 0;

        for (int num : nums) {

            // Remove elements greater than current number.
            while (!stack.isEmpty() && stack.peek() > num) {
                int removed = stack.pop();
                freq.put(removed, freq.get(removed) - 1);
            }

            // All elements in the stack can form a pair,
            // except elements equal to num.
            pairs += stack.size() - freq.getOrDefault(num, 0);

            stack.push(num);
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        return pairs;
    }
}