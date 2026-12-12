class Solution {
    private static final int MAX_TOKENS = 205;

    public String[] uncommonFromSentences(String s1, String s2) {
        String[] tokens = new String[MAX_TOKENS];
        int[] counts = new int[MAX_TOKENS];
        int uniqueCount = 0;

        uniqueCount = tallySentence(s1, tokens, counts, uniqueCount);
        uniqueCount = tallySentence(s2, tokens, counts, uniqueCount);

        int outLen = 0;
        for (int k = 0; k < uniqueCount; k++) {
            if (counts[k] == 1) {
                outLen++;
            }
        }

        String[] ans = new String[outLen];
        int idx = 0;
        for (int k = 0; k < uniqueCount; k++) {
            if (counts[k] == 1) {
                ans[idx++] = tokens[k];
            }
        }

        return ans;
    }

    private int tallySentence(String s, String[] tokens, int[] counts, int uniqueCount) {
        int len = s.length();
        int start = 0;

        while (start < len) {
            int end = start;
            while (end < len && s.charAt(end) != ' ') {
                end++;
            }
            int wordLen = end - start;

            int found = findSpan(tokens, uniqueCount, s, start, wordLen);
            if (found != -1) {
                counts[found]++;
            } else {
                tokens[uniqueCount] = s.substring(start, end);
                counts[uniqueCount] = 1;
                uniqueCount++;
            }

            start = (end < len) ? end + 1 : len;
        }

        return uniqueCount;
    }

    private int findSpan(String[] tokens, int uniqueCount, String s, int start, int wordLen) {
        for (int k = 0; k < uniqueCount; k++) {
            String tok = tokens[k];
            if (tok.length() != wordLen) {
                continue;
            }
            boolean match = true;
            for (int i = 0; i < wordLen; i++) {
                if (tok.charAt(i) != s.charAt(start + i)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return k;
            }
        }
        return -1;
    }
}