class Solution {
    public int firstUniqChar(String s) {
        int len = s.length();
        int[] counts = new int[26];

        for (int i = 0; i < len; i++) {
            counts[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < len; i++) {
            if (counts[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }
}