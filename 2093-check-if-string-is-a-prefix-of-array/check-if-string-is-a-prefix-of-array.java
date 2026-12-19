class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sLen = s.length();
        int n = words.length;
        int pos = 0;

        for (int i = 0; i < n; i++) {
            String w = words[i];
            int wLen = w.length();

            if (pos + wLen > sLen) {
                return false;
            }

            for (int j = 0; j < wLen; j++) {
                if (s.charAt(pos + j) != w.charAt(j)) {
                    return false;
                }
            }

            pos += wLen;
            if (pos == sLen) {
                return true;
            }
        }

        return false;
    }
}
