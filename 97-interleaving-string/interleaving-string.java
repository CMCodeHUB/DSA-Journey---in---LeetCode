class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length();
        int m = s2.length();
        if (n + m != s3.length()) {
            return false;
        }

        // Orient the 1D DP array along the shorter string for O(min(n, m)) space
        if (n < m) {
            String tmpStr = s1;
            s1 = s2;
            s2 = tmpStr;

            int tmpLen = n;
            n = m;
            m = tmpLen;
        }

        boolean[] dp = new boolean[m + 1];
        dp[0] = true;

        for (int j = 1; j <= m; j++) {
            dp[j] = dp[j - 1] && (s2.charAt(j - 1) == s3.charAt(j - 1));
        }

        for (int i = 1; i <= n; i++) {
            char c1 = s1.charAt(i - 1);
            dp[0] = dp[0] && (c1 == s3.charAt(i - 1));
            boolean rowPossible = dp[0];

            for (int j = 1; j <= m; j++) {
                char target = s3.charAt(i + j - 1);
                dp[j] = (dp[j] && c1 == target) || (dp[j - 1] && s2.charAt(j - 1) == target);
                rowPossible |= dp[j];
            }

            if (!rowPossible) {
                return false;
            }
        }

        return dp[m];
    }
}