class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a;
        long lb = b;
        long lc = c;

        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(ab, lc);

        long low = 1L;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + ((high - low) >>> 1);
            long count = (mid / la) + (mid / lb) + (mid / lc)
                       - (mid / ab) - (mid / ac) - (mid / bc)
                       + (mid / abc);

            if (count < n) {
                low = mid + 1L;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        while (y != 0L) {
            long rem = x % y;
            x = y;
            y = rem;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}