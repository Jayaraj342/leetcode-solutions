// N * L, N * L
class Solution {
    public long distinctNames(String[] ideas) {
        Set<String>[] arr = new HashSet[26];

        for (int i = 0; i < 26; i++) {
            arr[i] = new HashSet<>();
        }

        // Group suffixes by their first character.
        for (String idea : ideas) {
            int index = idea.charAt(0) - 'a';
            arr[index].add(idea.substring(1));
        }

        long res = 0;

        // Consider every pair of starting characters.
        for (int i = 0; i < 26; i++) {
            for (int j = i + 1; j < 26; j++) {
                int common = 0;

                // Count suffixes that exist in both groups.
                for (String suffix : arr[i]) {
                    if (arr[j].contains(suffix)) {
                        common++;
                    }
                }

                // Suffixes unique to each group.
                long uniqueI = arr[i].size() - common;
                long uniqueJ = arr[j].size() - common;

                // Each pair can be formed in both directions.
                res += uniqueI * uniqueJ * 2;
            }
        }

        return res;
    }
}