// TC : (N * L * 2^L)
class Solution {
    Map<String, Integer> memo;

    public int minStickers(String[] stickers, String target) {
        int[][] counts = new int[stickers.length][26];

        // Count characters in each sticker
        for (int i = 0; i < stickers.length; i++) {
            for (char c : stickers[i].toCharArray()) {
                counts[i][c - 'a']++;
            }
        }

        // Check whether every target character is available
        boolean[] available = new boolean[26];

        for (int[] sticker : counts) {
            for (int i = 0; i < 26; i++) {
                if (sticker[i] > 0) {
                    available[i] = true;
                }
            }
        }

        for (char c : target.toCharArray()) {
            if (!available[c - 'a']) {
                return -1;
            }
        }

        memo = new HashMap<>();
        return dfs(counts, target);
    }

    private int dfs(int[][] counts, String target) {
        if (target.isEmpty()) {
            return 0;
        }

        if (memo.containsKey(target)) {
            return memo.get(target);
        }

        int min = Integer.MAX_VALUE;

        for (int[] sticker : counts) {

            // Optimization:
            // If sticker doesn't contain the first character,
            // it cannot reduce the target.
            if (sticker[target.charAt(0) - 'a'] == 0) {
                continue;
            }

            String remaining = useSticker(target, sticker);

            int result = dfs(counts, remaining);

            if (result != Integer.MAX_VALUE) {
                min = Math.min(min, 1 + result);
            }
        }

        memo.put(target, min);
        return min;
    }

    private String useSticker(String target, int[] sticker) {
        int[] available = sticker.clone();
        StringBuilder remaining = new StringBuilder();

        for (char c : target.toCharArray()) {
            int idx = c - 'a';

            if (available[idx] > 0) {
                available[idx]--;
            } else {
                remaining.append(c);
            }
        }

        return remaining.toString();
    }
}