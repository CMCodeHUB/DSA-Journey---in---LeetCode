class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] buf = new char[n];

        for (int i = 0; i < n; i++) {
            buf[i] = s.charAt(i);
        }

        for (int i = 1; i < n; i += 2) {
            buf[i] = (char) (buf[i - 1] + (buf[i] - '0'));
        }

        return new String(buf);
    }
}