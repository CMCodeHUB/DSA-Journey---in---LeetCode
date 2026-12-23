class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        for (int i = 0; i < 26; i++) {
            lastPos[i] = -1;
        }

        long currentAppeal = 0L;
        long totalAppeal = 0L;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int prev = lastPos[c];
            currentAppeal += (long) (i - prev);
            totalAppeal += currentAppeal;
            lastPos[c] = i;
        }

        return totalAppeal;
    }
}
