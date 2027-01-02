class Solution {
    public int secondHighest(String s) {
        int digitMask = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int d = ch - '0';
                digitMask |= (1 << d);
            }
        }

        int largest = -1;
        for (int d = 9; d >= 0; d--) {
            if (((digitMask >>> d) & 1) != 0) {
                if (largest == -1) {
                    largest = d;
                } else {
                    return d;
                }
            }
        }

        return -1;
    }
}
