class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int i = 0; i < 26; i++) {
            rank[order.charAt(i) - 'a'] = i;
        }

        for (int i = 0, n = words.length - 1; i < n; i++) {
            if (!isOrdered(words[i], words[i + 1], rank)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isOrdered(String a, String b, int[] rank) {
        int lenA = a.length();
        int lenB = b.length();
        int minLen = (lenA < lenB) ? lenA : lenB;

        for (int j = 0; j < minLen; j++) {
            int rA = rank[a.charAt(j) - 'a'];
            int rB = rank[b.charAt(j) - 'a'];
            if (rA != rB) {
                return rA < rB;
            }
        }

        return lenA <= lenB;
    }
}