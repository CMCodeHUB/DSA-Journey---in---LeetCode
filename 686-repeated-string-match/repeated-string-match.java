class Solution {
    public int repeatedStringMatch(String a, String b) {
        int m = a.length();
        int n = b.length();

        int[] lps = new int[n];
        int len = 0;
        int i = 1;
        while (i < n) {
            if (b.charAt(i) == b.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else if (len != 0) {
                len = lps[len - 1];
            } else {
                lps[i] = 0;
                i++;
            }
        }

        int maxReps = (n + m - 1) / m + 1;
        int limit = maxReps * m;
        int q = 0;
        int aIdx = 0;

        for (int idx = 0; idx < limit; idx++) {
            char ca = a.charAt(aIdx);
            while (q > 0 && ca != b.charAt(q)) {
                q = lps[q - 1];
            }
            if (ca == b.charAt(q)) {
                q++;
            }
            if (q == n) {
                return (idx / m) + 1;
            }

            aIdx++;
            if (aIdx == m) {
                aIdx = 0;
            }
        }

        return -1;
    }
}
