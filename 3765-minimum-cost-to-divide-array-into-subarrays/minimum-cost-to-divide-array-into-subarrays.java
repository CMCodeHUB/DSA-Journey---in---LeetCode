class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long totalCost = c[n];
        long kl = k;
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            long si = s[i];
            long ci = c[i];
            long best = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {
                long cj = c[j];
                long candidate = dp[j] + si * (ci - cj) + kl * (totalCost - cj);
                if (candidate < best) {
                    best = candidate;
                }
            }

            dp[i] = best;
        }

        return dp[n];
    }
}
