class Solution {
    private static final int MAX_VAL = 10000;

    public boolean hasGroupsSizeX(int[] deck) {
        int n = deck.length;
        if (n < 2) {
            return false;
        }

        int[] freq = new int[MAX_VAL];
        for (int i = 0; i < n; i++) {
            freq[deck[i]]++;
        }

        int g = 0;
        for (int v = 0; v < MAX_VAL; v++) {
            int count = freq[v];
            if (count > 0) {
                g = (g == 0) ? count : gcd(g, count);
                if (g == 1) {
                    return false;
                }
            }
        }

        return g >= 2;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}