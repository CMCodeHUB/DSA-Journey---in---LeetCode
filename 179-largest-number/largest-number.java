class Solution {
    public String largestNumber(int[] nums) {
        int n = nums.length;
        int[] vals = new int[n];
        for (int i = 0; i < n; i++) {
            vals[i] = nums[i];
        }

        for (int i = 0; i < n - 1; i++) {
            int bestIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (shouldComeBefore(vals[j], vals[bestIdx])) {
                    bestIdx = j;
                }
            }
            if (bestIdx != i) {
                int tmp = vals[i];
                vals[i] = vals[bestIdx];
                vals[bestIdx] = tmp;
            }
        }

        if (vals[0] == 0) {
            return "0";
        }

        char[] out = new char[n * 10];
        int outLen = 0;
        char[] tmpDigits = new char[10];

        for (int i = 0; i < n; i++) {
            int len = writeDigits(vals[i], tmpDigits);
            for (int d = 0; d < len; d++) {
                out[outLen++] = tmpDigits[d];
            }
        }

        return new String(out, 0, outLen);
    }

    private static boolean shouldComeBefore(int a, int b) {
        if (a == b) {
            return false;
        }
        char[] bufA = new char[10];
        char[] bufB = new char[10];
        int lenA = writeDigits(a, bufA);
        int lenB = writeDigits(b, bufB);
        int total = lenA + lenB;

        for (int i = 0; i < total; i++) {
            char cAB = (i < lenA) ? bufA[i] : bufB[i - lenA];
            char cBA = (i < lenB) ? bufB[i] : bufA[i - lenB];
            if (cAB != cBA) {
                return cAB > cBA;
            }
        }
        return false;
    }

    private static int writeDigits(int x, char[] out) {
        if (x == 0) {
            out[0] = '0';
            return 1;
        }
        int pos = 10;
        long val = x;
        while (val > 0L) {
            out[--pos] = (char) ('0' + (int) (val % 10L));
            val /= 10L;
        }
        int len = 10 - pos;
        for (int i = 0; i < len; i++) {
            out[i] = out[pos + i];
        }
        return len;
    }
}
