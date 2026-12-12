import java.util.Arrays;

class Solution {
    private static final int[] ROW_MAP = {
        2, // a
        3, // b
        3, // c
        2, // d
        1, // e
        2, // f
        2, // g
        2, // h
        1, // i
        2, // j
        2, // k
        2, // l
        3, // m
        3, // n
        1, // o
        1, // p
        1, // q
        1, // r
        2, // s
        1, // t
        1, // u
        3, // v
        1, // w
        3, // x
        1, // y
        3  // z
    };

    public String[] findWords(String[] words) {
        int n = words.length;
        String[] matched = new String[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            String word = words[i];
            int len = word.length();
            int targetRow = rowOf(word.charAt(0));
            boolean sameRow = true;

            for (int j = 1; j < len; j++) {
                if (rowOf(word.charAt(j)) != targetRow) {
                    sameRow = false;
                    break;
                }
            }

            if (sameRow) {
                matched[count++] = word;
            }
        }

        return Arrays.copyOf(matched, count);
    }

    private static int rowOf(char ch) {
        int lower = (ch >= 'A' && ch <= 'Z') ? (ch + 32) : ch;
        return ROW_MAP[lower - 'a'];
    }
}