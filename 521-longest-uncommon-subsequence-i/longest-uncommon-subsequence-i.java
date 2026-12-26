class Solution {
    public int findLUSlength(String a, String b) {
        int lenA = a.length();
        int lenB = b.length();

        if (lenA == lenB) {
            boolean same = true;
            for (int i = 0; i < lenA; i++) {
                if (a.charAt(i) != b.charAt(i)) {
                    same = false;
                    break;
                }
            }
            if (same) {
                return -1;
            }
        }

        return (lenA > lenB) ? lenA : lenB;
    }
}
