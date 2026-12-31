class Solution {
    public int numSpecialEquivGroups(String[] words) {
        int n = words.length;
        int cap = 2048;
        int mask = cap - 1;

        byte[] used = new byte[cap];
        long[] hashes = new long[cap];
        byte[] sigs = new byte[cap * 52];
        byte[] curSig = new byte[52];

        int groupCount = 0;

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < 52; k++) {
                curSig[k] = 0;
            }

            String word = words[i];
            int len = word.length();
            for (int j = 0; j < len; j++) {
                int base = (j & 1) == 0 ? 0 : 26;
                curSig[base + (word.charAt(j) - 'a')]++;
            }

            long h = 0x517CC1B727220A95L;
            for (int k = 0; k < 52; k++) {
                h ^= (curSig[k] & 0xFFL) + 0x9E3779B97F4A7C15L + (h << 6) + (h >>> 2);
            }
            h ^= h >>> 33;
            h *= 0xFF51AFD7ED558CCDL;
            h ^= h >>> 33;

            int slot = ((int) (h ^ (h >>> 32))) & mask;
            while (true) {
                if (used[slot] == 0) {
                    used[slot] = 1;
                    hashes[slot] = h;
                    int offset = slot * 52;
                    for (int k = 0; k < 52; k++) {
                        sigs[offset + k] = curSig[k];
                    }
                    groupCount++;
                    break;
                }
                if (hashes[slot] == h && matchesSig(sigs, slot * 52, curSig)) {
                    break;
                }
                slot = (slot + 1) & mask;
            }
        }

        return groupCount;
    }

    private static boolean matchesSig(byte[] sigs, int offset, byte[] curSig) {
        for (int k = 0; k < 52; k++) {
            if (sigs[offset + k] != curSig[k]) {
                return false;
            }
        }
        return true;
    }
}
