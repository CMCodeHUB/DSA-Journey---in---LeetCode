class Solution {
    public boolean wordPattern(String pattern, String s) {
        int pLen = pattern.length();
        int sLen = s.length();

        int[] charStart = new int[26];
        int[] charLen = new int[26];
        for (int i = 0; i < 26; i++) {
            charStart[i] = -1;
        }

        int start = 0;
        for (int i = 0; i < pLen; i++) {
            if (start >= sLen) {
                return false;
            }

            int end = start;
            while (end < sLen && s.charAt(end) != ' ') {
                end++;
            }
            int wordLen = end - start;
            int ch = pattern.charAt(i) - 'a';

            if (charStart[ch] == -1) {
                for (int o = 0; o < 26; o++) {
                    if (o != ch && charStart[o] != -1 && regionEquals(s, charStart[o], charLen[o], start, wordLen)) {
                        return false;
                    }
                }
                charStart[ch] = start;
                charLen[ch] = wordLen;
            } else if (!regionEquals(s, charStart[ch], charLen[ch], start, wordLen)) {
                return false;
            }

            start = (end < sLen) ? end + 1 : sLen;
        }

        return start == sLen;
    }

    private boolean regionEquals(String s, int aStart, int aLen, int bStart, int bLen) {
        if (aLen != bLen) {
            return false;
        }
        for (int k = 0; k < aLen; k++) {
            if (s.charAt(aStart + k) != s.charAt(bStart + k)) {
                return false;
            }
        }
        return true;
    }
}