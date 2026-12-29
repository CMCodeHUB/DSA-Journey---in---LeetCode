class Solution {
    public String reverseStr(String s, int k) {
        int n = s.length();
        char[] buf = new char[n];

        for (int i = 0; i < n; i++) {
            buf[i] = s.charAt(i);
        }

        int step = k << 1;
        for (int start = 0; start < n; start += step) {
            int left = start;
            int right = start + k - 1;
            if (right >= n) {
                right = n - 1;
            }

            while (left < right) {
                char tmp = buf[left];
                buf[left] = buf[right];
                buf[right] = tmp;
                left++;
                right--;
            }
        }

        return new String(buf, 0, n);
    }
}
