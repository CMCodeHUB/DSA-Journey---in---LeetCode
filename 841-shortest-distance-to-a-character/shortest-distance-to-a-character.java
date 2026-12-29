class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];

        int prevPos = -n;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                prevPos = i;
            }
            ans[i] = i - prevPos;
        }

        int nextPos = n << 1;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                nextPos = i;
            }
            int rightDist = nextPos - i;
            if (rightDist < ans[i]) {
                ans[i] = rightDist;
            }
        }

        return ans;
    }
}
