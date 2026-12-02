// n^2, n
class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = scores.length;

        Pair[] players = new Pair[n];
        for (int i = 0; i < n; i++) {
            players[i] = new Pair(scores[i], ages[i]);
        }

        // Sort by score first.
        // For equal scores, sort by age so that equal-score players
        // don't violate the conflict condition.
        Arrays.sort(players, (a, b) -> {
            if (a.score != b.score) {
                return Integer.compare(a.score, b.score);
            }
            return Integer.compare(a.age, b.age);
        });

        int[] dp = new int[n];
        int maxScore = 0;

        for (int i = 0; i < n; i++) {
            // Best team score ending with player i.
            // Start with only the current player.
            dp[i] = players[i].score;

            // Add player i after a previous player j if
            // j's age <= i's age.
            //
            // Since players are sorted by score, this also guarantees
            // score[j] <= score[i], so there is no conflict.
            for (int j = 0; j < i; j++) {
                if (players[j].age <= players[i].age) {
                    dp[i] = Math.max(dp[i], players[i].score + dp[j]);
                }
            }

            maxScore = Math.max(maxScore, dp[i]);
        }

        return maxScore;
    }

    static class Pair {
        int score;
        int age;

        Pair(int score, int age) {
            this.score = score;
            this.age = age;
        }
    }
}