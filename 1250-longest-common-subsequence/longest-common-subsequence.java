class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        String a = text1;
        String b = text2;
        if (a.length() < b.length()) {
            a = text2;
            b = text1;
        }

        int m = a.length();
        int k = b.length();
        int[] dp = new int[k + 1];

        for (int i = 1; i <= m; i++) {
            char ca = a.charAt(i - 1);
            int prevDiag = 0;

            for (int j = 1; j <= k; j++) {
                int saved = dp[j];
                if (ca == b.charAt(j - 1)) {
                    dp[j] = prevDiag + 1;
                } else {
                    int up = dp[j];
                    int left = dp[j - 1];
                    dp[j] = (up > left) ? up : left;
                }
                prevDiag = saved;
            }
        }

        return dp[k];
    }
}
