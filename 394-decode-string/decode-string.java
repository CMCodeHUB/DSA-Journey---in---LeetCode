class Solution {
    private static final int MAX_OUT = 100_005;
    private static final int MAX_DEPTH = 32;

    public String decodeString(String s) {
        int n = s.length();
        char[] buf = new char[MAX_OUT];
        int outLen = 0;

        int[] repeatStack = new int[MAX_DEPTH];
        int[] lenStack = new int[MAX_DEPTH];
        int top = 0;

        int k = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                repeatStack[top] = k;
                lenStack[top] = outLen;
                top++;
                k = 0;
            } else if (ch == ']') {
                top--;
                int repeat = repeatStack[top];
                int segStart = lenStack[top];
                int segLen = outLen - segStart;

                for (int r = 1; r < repeat; r++) {
                    for (int j = 0; j < segLen; j++) {
                        buf[outLen++] = buf[segStart + j];
                    }
                }
            } else {
                buf[outLen++] = ch;
            }
        }

        return new String(buf, 0, outLen);
    }
}
