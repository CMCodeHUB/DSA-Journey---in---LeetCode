class Solution {
    public int calculate(String s) {
        int n = s.length();
        int runningSum = 0;
        int lastTerm = 0;
        long currentNum = 0L;
        char op = '+';

        for (int i = 0; i <= n; i++) {
            char ch = (i < n) ? s.charAt(i) : '+';

            if (ch >= '0' && ch <= '9') {
                currentNum = currentNum * 10L + (ch - '0');
                continue;
            }

            if (ch == ' ' && i < n) {
                continue;
            }

            int val = (int) currentNum;
            if (op == '+') {
                runningSum += lastTerm;
                lastTerm = val;
            } else if (op == '-') {
                runningSum += lastTerm;
                lastTerm = -val;
            } else if (op == '*') {
                lastTerm *= val;
            } else if (op == '/') {
                lastTerm /= val;
            }

            op = ch;
            currentNum = 0L;
        }

        return runningSum + lastTerm;
    }
}
