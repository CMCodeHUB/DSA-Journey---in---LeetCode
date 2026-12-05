class Solution {
    public String resultingString(String s) {
        int n = s.length();
        if (n <= 1) {
            return s;
        }

        char[] buf = s.toCharArray();
        int top = -1;

        for (int i = 0; i < n; i++) {
            char curr = buf[i];
            if (top >= 0) {
                int diff = buf[top] - curr;
                if (diff < 0) {
                    diff = -diff;
                }
                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }
            buf[++top] = curr;
        }

        return new String(buf, 0, top + 1);
    }
}