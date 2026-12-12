class Solution {
    public int countCharacters(String[] words, String chars) {
        int cLen = chars.length();
        int[] avail = new int[26];
        for (int i = 0; i < cLen; i++) {
            avail[chars.charAt(i) - 'a']++;
        }

        int[] need = new int[26];
        int totalLen = 0;

        for (int i = 0, n = words.length; i < n; i++) {
            String word = words[i];
            int wLen = word.length();
            if (wLen > cLen) {
                continue;
            }

            for (int c = 0; c < 26; c++) {
                need[c] = 0;
            }
            for (int j = 0; j < wLen; j++) {
                need[word.charAt(j) - 'a']++;
            }

            boolean good = true;
            for (int c = 0; c < 26; c++) {
                if (need[c] > avail[c]) {
                    good = false;
                    break;
                }
            }

            if (good) {
                totalLen += wLen;
            }
        }

        return totalLen;
    }
}