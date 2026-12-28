class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freq = new int[26];
        int maxFreq = 0;
        int maxIdx = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            int cnt = ++freq[idx];
            if (cnt > maxFreq) {
                maxFreq = cnt;
                maxIdx = idx;
            }
        }

        if (maxFreq > (n + 1) / 2) {
            return "";
        }

        char[] out = new char[n];
        int pos = 0;

        char topChar = (char) ('a' + maxIdx);
        for (int k = 0; k < maxFreq; k++) {
            out[pos] = topChar;
            pos += 2;
            if (pos >= n) {
                pos = 1;
            }
        }

        for (int c = 0; c < 26; c++) {
            if (c == maxIdx) {
                continue;
            }
            char ch = (char) ('a' + c);
            int cnt = freq[c];
            for (int k = 0; k < cnt; k++) {
                out[pos] = ch;
                pos += 2;
                if (pos >= n) {
                    pos = 1;
                }
            }
        }

        return new String(out, 0, n);
    }
}
