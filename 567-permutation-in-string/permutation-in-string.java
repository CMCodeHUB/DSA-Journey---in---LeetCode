class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if (n1 > n2) {
            return false;
        }

        int[] delta = new int[26];
        for (int i = 0; i < n1; i++) {
            delta[s1.charAt(i) - 'a']--;
            delta[s2.charAt(i) - 'a']++;
        }

        int diffCount = 0;
        for (int c = 0; c < 26; c++) {
            if (delta[c] != 0) {
                diffCount++;
            }
        }
        if (diffCount == 0) {
            return true;
        }

        for (int i = n1; i < n2; i++) {
            int inIdx = s2.charAt(i) - 'a';
            if (delta[inIdx] == 0) {
                diffCount++;
            }
            delta[inIdx]++;
            if (delta[inIdx] == 0) {
                diffCount--;
            }

            int outIdx = s2.charAt(i - n1) - 'a';
            if (delta[outIdx] == 0) {
                diffCount++;
            }
            delta[outIdx]--;
            if (delta[outIdx] == 0) {
                diffCount--;
            }

            if (diffCount == 0) {
                return true;
            }
        }

        return false;
    }
}
