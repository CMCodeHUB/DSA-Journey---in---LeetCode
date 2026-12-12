class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] req = new int[26];
        for (int i = 0, len = licensePlate.length(); i < len; i++) {
            char ch = licensePlate.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                req[ch - 'A']++;
            } else if (ch >= 'a' && ch <= 'z') {
                req[ch - 'a']++;
            }
        }

        String best = null;
        int bestLen = Integer.MAX_VALUE;
        int[] freq = new int[26];

        for (int i = 0, n = words.length; i < n; i++) {
            String word = words[i];
            int wLen = word.length();
            if (wLen >= bestLen) {
                continue;
            }

            for (int c = 0; c < 26; c++) {
                freq[c] = 0;
            }
            for (int j = 0; j < wLen; j++) {
                freq[word.charAt(j) - 'a']++;
            }

            boolean completes = true;
            for (int c = 0; c < 26; c++) {
                if (freq[c] < req[c]) {
                    completes = false;
                    break;
                }
            }

            if (completes) {
                best = word;
                bestLen = wLen;
            }
        }

        return best;
    }
}