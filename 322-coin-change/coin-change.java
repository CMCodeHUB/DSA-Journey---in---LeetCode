class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }

        int inf = amount + 1;
        int[] dp = new int[amount + 1];
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            dp[a] = inf;
        }

        int n = coins.length;
        for (int a = 1; a <= amount; a++) {
            int best = inf;
            for (int i = 0; i < n; i++) {
                int coin = coins[i];
                if (coin <= a) {
                    int prev = dp[a - coin];
                    if (prev < best) {
                        best = prev + 1;
                    }
                }
            }
            dp[a] = best;
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}
