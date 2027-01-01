class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int read = 0;
        int write = 0;

        while (read < n) {
            char ch = chars[read];
            int start = read;
            while (read < n && chars[read] == ch) {
                read++;
            }

            int count = read - start;
            chars[write++] = ch;

            if (count > 1) {
                int div = 1;
                while (count / div >= 10) {
                    div *= 10;
                }
                while (div > 0) {
                    int digit = count / div;
                    chars[write++] = (char) ('0' + digit);
                    count -= digit * div;
                    div /= 10;
                }
            }
        }

        return write;
    }
}
