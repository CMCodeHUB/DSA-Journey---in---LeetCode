class Solution {
    public String sortString(String s) {
        int n = s.length();
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        char[] out = new char[n];
        int pos = 0;
        int remaining = n;

        while (remaining > 0) {
            for (int c = 0; c < 26; c++) {
                if (freq[c] > 0) {
                    out[pos++] = (char) ('a' + c);
                    freq[c]--;
                    remaining--;
                }
            }

            for (int c = 25; c >= 0; c--) {
                if (freq[c] > 0) {
                    out[pos++] = (char) ('a' + c);
                    freq[c]--;
                    remaining--;
                }
            }
        }

        return new String(out);
    }
}