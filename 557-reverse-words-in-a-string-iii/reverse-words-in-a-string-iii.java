class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        char[] buf = new char[n];

        for (int i = 0; i < n; i++) {
            buf[i] = s.charAt(i);
        }

        int start = 0;
        for (int i = 0; i <= n; i++) {
            if (i == n || buf[i] == ' ') {
                int left = start;
                int right = i - 1;
                while (left < right) {
                    char tmp = buf[left];
                    buf[left] = buf[right];
                    buf[right] = tmp;
                    left++;
                    right--;
                }
                start = i + 1;
            }
        }

        return new String(buf, 0, n);
    }
}
