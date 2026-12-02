// https://leetcode.com/problems/parallel-courses-ii
// 3^n, 2^n
class Solution {
    int[] prerequisites;
    int[] dp;
    int k;

    public int minNumberOfSemesters(int n, int[][] dependencies, int k) {
        prerequisites = new int[n]; // This array contains all the courses required by a destination course.
        dp = new int[1 << n];
        Arrays.fill(dp, -1);
        this.k = k;

        for (int[] dependency : dependencies) {
            prerequisites[dependency[1] - 1] |= (1 << dependency[0] - 1);
        }

        int maskWhenNoCourseTaken = 0;
        //Initially no course will be taken, so every ith bit as 1.
        for (int i = 0; i < n; i++) {
            maskWhenNoCourseTaken |= (1 << i);
        }

        return findMinSemesters(maskWhenNoCourseTaken);
    }

    private int findMinSemesters(int currentMask) {
        if (currentMask == 0)
            return 0;
        else if (dp[currentMask] != -1)
            return dp[currentMask];
        else {
            List<Integer> bucket = new ArrayList<>();
            for (int i = 0; i < prerequisites.length; i++) {
                //Check if ith course is not previously taken and its prerequisites are already visited/completed,
                //then add ith course into bucket.
                if (((1 << i) & currentMask) != 0 && (prerequisites[i] & currentMask) == 0) {
                    bucket.add(i);
                }
            }

            //If bucket with available courses is greater than k then find all possible combination
            //and get min number of semesters to complete rest of courses.
            if (bucket.size() > k) {
                int ans = Integer.MAX_VALUE;
                List<Integer> combinations = new ArrayList<>();
                getAllCombination(combinations, bucket, k, currentMask, 0);
                for (int comb : combinations) {
                    ans = Math.min(1 + findMinSemesters(comb), ans);
                }
                dp[currentMask] = ans;
            } else { //If you can take all available courses in single semester.
                int temp = currentMask;
                //Making bit of all available courses to 0(means course is completed), since order won't matter here.
                for (int zeroIndegreeCourse : bucket)
                    temp = (1 << zeroIndegreeCourse) ^ temp;

                dp[currentMask] = 1 + findMinSemesters(temp);
            }

            return dp[currentMask];
        }
    }

    private static void getAllCombination(List<Integer> ans, List<Integer> bucket, int k, int currentMask, int currentCourse) {
        if (k == 0) {
            ans.add(currentMask);
        }

        for (int i = currentCourse; i < bucket.size(); i++) {
            //Making ith course to zero(means completed)
            int temp = (1 << bucket.get(i)) ^ currentMask;
            getAllCombination(ans, bucket, k - 1, temp, i + 1);
        }
    }
}