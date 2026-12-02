// https://leetcode.com/problems/minimum-operations-to-make-every-element-palindromic

class Solution {
    private static final List<Long>[] PALINDROMES = buildPalindromes();

    public long minOperations(int[] A) {
        long operations = 0;

        for (int num : A) {
            List<Long> palindromes = PALINDROMES[num & 1];

            int idx = Collections.binarySearch(palindromes, (long) num);

            if (idx < 0) {
                idx = -(idx + 1);
            }

            long closest = Math.abs(num - palindromes.get(idx));

            if (idx != 0) {
                closest = Math.min(
                        closest,
                        Math.abs(num - palindromes.get(idx - 1))
                );
            }

            operations += closest / 2;
        }

        return operations;
    }

    private static List<Long>[] buildPalindromes() {
        List<Long>[] palindromes = new ArrayList[2];
        palindromes[0] = new ArrayList<>();
        palindromes[1] = new ArrayList<>();

        for (int i = 1; i < 100_000; i++) {
            String s = String.valueOf(i);
            String rev = new StringBuilder(s).reverse().toString();

            // Odd length: mirror all but the last digit : abc|cba
            addPalindrome(palindromes, s.substring(0, s.length() - 1) + rev);

            // Even length: mirror the entire number: abc|cba
            addPalindrome(palindromes, s + rev);
        }

        Collections.sort(palindromes[0]);
        Collections.sort(palindromes[1]);

        return palindromes;
    }

    private static void addPalindrome(List<Long>[] palindromes, String value) {
        long palindrome = Long.parseLong(value);

        palindromes[(int) (palindrome & 1)].add(palindrome);
    }
}