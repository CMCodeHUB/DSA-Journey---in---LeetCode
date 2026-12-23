import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int STRIDE = 11;

    public List<String> topKFrequent(String[] words, int k) {
        int n = words.length;
        char[] slab = new char[n * STRIDE];
        int[] wordLen = new int[n];
        int[] wordFreq = new int[n];
        int uniqueCount = 0;

        for (int i = 0; i < n; i++) {
            String w = words[i];
            int len = w.length();
            int found = -1;

            for (int u = 0; u < uniqueCount; u++) {
                if (wordLen[u] == len && equalsSlab(slab, u * STRIDE, w, len)) {
                    found = u;
                    break;
                }
            }

            if (found != -1) {
                wordFreq[found]++;
            } else {
                int base = uniqueCount * STRIDE;
                for (int c = 0; c < len; c++) {
                    slab[base + c] = w.charAt(c);
                }
                wordLen[uniqueCount] = len;
                wordFreq[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        int[] order = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            order[i] = i;
        }

        for (int i = 0; i < uniqueCount - 1; i++) {
            int bestPos = i;
            int bestIdx = order[bestPos];
            for (int j = i + 1; j < uniqueCount; j++) {
                int candIdx = order[j];
                if (comesBefore(candIdx, bestIdx, slab, wordLen, wordFreq)) {
                    bestPos = j;
                    bestIdx = candIdx;
                }
            }
            if (bestPos != i) {
                int tmp = order[i];
                order[i] = order[bestPos];
                order[bestPos] = tmp;
            }
        }

        List<String> result = new ArrayList<>(k);
        for (int i = 0; i < k; i++) {
            int idx = order[i];
            result.add(new String(slab, idx * STRIDE, wordLen[idx]));
        }
        return result;
    }

    private static boolean equalsSlab(char[] slab, int base, String w, int len) {
        for (int c = 0; c < len; c++) {
            if (slab[base + c] != w.charAt(c)) {
                return false;
            }
        }
        return true;
    }

    private static boolean comesBefore(
            int a, int b, char[] slab, int[] wordLen, int[] wordFreq) {
        int fa = wordFreq[a];
        int fb = wordFreq[b];
        if (fa != fb) {
            return fa > fb;
        }
        int baseA = a * STRIDE;
        int baseB = b * STRIDE;
        int lenA = wordLen[a];
        int lenB = wordLen[b];
        int minLen = (lenA < lenB) ? lenA : lenB;

        for (int c = 0; c < minLen; c++) {
            char ca = slab[baseA + c];
            char cb = slab[baseB + c];
            if (ca != cb) {
                return ca < cb;
            }
        }
        return lenA < lenB;
    }
}
