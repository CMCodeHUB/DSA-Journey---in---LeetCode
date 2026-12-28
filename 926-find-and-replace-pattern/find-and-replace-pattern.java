import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        int numWords = words.length;
        int len = pattern.length();
        List<String> ans = new ArrayList<>();

        int[] p2w = new int[26];
        int[] w2p = new int[26];

        for (int i = 0; i < numWords; i++) {
            String word = words[i];

            for (int k = 0; k < 26; k++) {
                p2w[k] = -1;
                w2p[k] = -1;
            }

            boolean match = true;
            for (int j = 0; j < len; j++) {
                int p = pattern.charAt(j) - 'a';
                int w = word.charAt(j) - 'a';

                if (p2w[p] == -1 && w2p[w] == -1) {
                    p2w[p] = w;
                    w2p[w] = p;
                } else if (p2w[p] != w || w2p[w] != p) {
                    match = false;
                    break;
                }
            }

            if (match) {
                ans.add(word);
            }
        }

        return ans;
    }
}
