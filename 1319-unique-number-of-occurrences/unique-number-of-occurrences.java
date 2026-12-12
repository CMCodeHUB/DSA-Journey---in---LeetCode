class Solution {
    private static final int OFFSET = 1000;
    private static final int RANGE = 2001;

    public boolean uniqueOccurrences(int[] arr) {
        int[] freq = new int[RANGE];
        for (int i = 0, n = arr.length; i < n; i++) {
            freq[arr[i] + OFFSET]++;
        }

        long[] seenBits = new long[16];
        for (int v = 0; v < RANGE; v++) {
            int c = freq[v];
            if (c > 0) {
                int word = c >>> 6;
                long bit = 1L << (c & 63);
                if ((seenBits[word] & bit) != 0L) {
                    return false;
                }
                seenBits[word] |= bit;
            }
        }

        return true;
    }
}