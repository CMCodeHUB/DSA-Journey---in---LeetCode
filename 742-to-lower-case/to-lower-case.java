class Solution {
    public String toLowerCase(String s) {
        int n = s.length();
        char[] out = new char[n];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                out[i] = (char) (ch + 32);
            } else {
                out[i] = ch;
            }
        }

        return new String(out, 0, n);
    }
}
