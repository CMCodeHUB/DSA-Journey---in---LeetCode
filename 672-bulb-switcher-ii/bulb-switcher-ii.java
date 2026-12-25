class Solution {
    public int flipLights(int n, int presses) {
        int k = (n < 6) ? n : 6;
        long seen = 0L;
        int distinct = 0;

        for (int mask = 0; mask < 16; mask++) {
            int p1 = mask & 1;
            int p2 = (mask >>> 1) & 1;
            int p3 = (mask >>> 2) & 1;
            int p4 = (mask >>> 3) & 1;

            int minPresses = p1 + p2 + p3 + p4;
            if (minPresses > presses || (((presses - minPresses) & 1) != 0)) {
                continue;
            }

            int state = 0;
            for (int j = 1; j <= k; j++) {
                int on = 1;
                on ^= p1;
                if ((j & 1) == 0) {
                    on ^= p2;
                } else {
                    on ^= p3;
                }
                if (((j - 1) % 3) == 0) {
                    on ^= p4;
                }
                if (on != 0) {
                    state |= (1 << (j - 1));
                }
            }

            long bit = 1L << state;
            if ((seen & bit) == 0L) {
                seen |= bit;
                distinct++;
            }
        }

        return distinct;
    }
}
