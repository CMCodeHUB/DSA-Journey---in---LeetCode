import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int WINDOW = 10;
    private static final int MASK = (1 << (WINDOW * 2)) - 1;
    private static final int BITSET_WORDS = (1 << (WINDOW * 2)) >>> 6;

    public List<String> findRepeatedDnaSequences(String s) {
        int n = s.length();
        List<String> result = new ArrayList<>();
        if (n <= WINDOW) {
            return result;
        }

        long[] seen = new long[BITSET_WORDS];
        long[] added = new long[BITSET_WORDS];

        int code = 0;
        for (int i = 0; i < n; i++) {
            int bits = encode(s.charAt(i));
            code = ((code << 2) | bits) & MASK;

            if (i >= WINDOW - 1) {
                int word = code >>> 6;
                long maskBit = 1L << (code & 63);

                if ((seen[word] & maskBit) == 0L) {
                    seen[word] |= maskBit;
                } else if ((added[word] & maskBit) == 0L) {
                    added[word] |= maskBit;
                    result.add(s.substring(i - WINDOW + 1, i + 1));
                }
            }
        }

        return result;
    }

    private static int encode(char ch) {
        if (ch == 'A') {
            return 0;
        }
        if (ch == 'C') {
            return 1;
        }
        if (ch == 'G') {
            return 2;
        }
        return 3;
    }
}
