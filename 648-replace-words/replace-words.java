import java.util.List;

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        int dictLen = dictionary.size();
        int maxNodes = dictLen * 100 + 1;
        int tableSize = maxNodes * 26;

        int[] nextNode = new int[tableSize];
        for (int idx = 0; idx < tableSize; idx++) {
            nextNode[idx] = -1;
        }
        int[] rootLen = new int[maxNodes];
        int nodeCount = 1;

        for (int d = 0; d < dictLen; d++) {
            String root = dictionary.get(d);
            int rLen = root.length();
            int cur = 0;
            for (int j = 0; j < rLen; j++) {
                int c = root.charAt(j) - 'a';
                int edgeSlot = cur * 26 + c;
                int nxt = nextNode[edgeSlot];
                if (nxt == -1) {
                    nxt = nodeCount++;
                    nextNode[edgeSlot] = nxt;
                }
                cur = nxt;
            }
            if (rootLen[cur] == 0) {
                rootLen[cur] = rLen;
            }
        }

        int n = sentence.length();
        char[] out = new char[n];
        int writePos = 0;
        int i = 0;

        while (i < n) {
            int wordStart = i;
            int node = 0;
            boolean replaced = false;

            while (i < n && sentence.charAt(i) != ' ') {
                if (node >= 0) {
                    int c = sentence.charAt(i) - 'a';
                    node = nextNode[node * 26 + c];
                    if (node >= 0 && rootLen[node] > 0) {
                        int matchedLen = rootLen[node];
                        for (int k = 0; k < matchedLen; k++) {
                            out[writePos++] = sentence.charAt(wordStart + k);
                        }
                        while (i < n && sentence.charAt(i) != ' ') {
                            i++;
                        }
                        replaced = true;
                        break;
                    }
                }
                i++;
            }

            if (!replaced) {
                for (int p = wordStart; p < i; p++) {
                    out[writePos++] = sentence.charAt(p);
                }
            }

            if (i < n && sentence.charAt(i) == ' ') {
                out[writePos++] = ' ';
                i++;
            }
        }

        return new String(out, 0, writePos);
    }
}
