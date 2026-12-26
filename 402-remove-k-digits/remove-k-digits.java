class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        char[] stack = new char[n];
        int top = 0;
        int rem = k;

        for (int i = 0; i < n; i++) {
            char ch = num.charAt(i);
            while (top > 0 && rem > 0 && stack[top - 1] > ch) {
                top--;
                rem--;
            }
            stack[top++] = ch;
        }

        top -= rem;

        int start = 0;
        while (start < top && stack[start] == '0') {
            start++;
        }

        if (start == top) {
            return "0";
        }

        return new String(stack, start, top - start);
    }
}
