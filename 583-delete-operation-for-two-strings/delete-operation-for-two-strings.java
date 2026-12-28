class Solution {
    public int minDistance(String word1, String word2) {
        String a = word1;
        String b = word2;
        if (a.length() < b.length()) {
            a = word2;
            b = word1;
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

        int lcs = dp[k];
        return m + k - (lcs << 1);
    }
}
