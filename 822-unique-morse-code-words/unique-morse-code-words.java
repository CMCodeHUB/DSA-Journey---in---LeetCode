class Solution {
    private static final String[] MORSE = {
        ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
        ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.",
        "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."
    };

    public int uniqueMorseRepresentations(String[] words) {
        int n = words.length;
        long[] seen = new long[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            String word = words[i];
            long bits = 0L;
            int bitLen = 0;

            for (int j = 0, wLen = word.length(); j < wLen; j++) {
                String code = MORSE[word.charAt(j) - 'a'];
                for (int k = 0, cLen = code.length(); k < cLen; k++) {
                    bits = (bits << 1) | (code.charAt(k) == '-' ? 1L : 0L);
                    bitLen++;
                }
            }

            long key = ((long) bitLen << 48) | bits;
            boolean exists = false;
            for (int u = 0; u < count; u++) {
                if (seen[u] == key) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                seen[count++] = key;
            }
        }

        return count;
    }
}