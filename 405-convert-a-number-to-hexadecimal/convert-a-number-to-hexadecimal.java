class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }

        char[] buf = new char[8];
        int pos = 7;

        while (num != 0 && pos >= 0) {
            int nibble = num & 0xF;
            buf[pos--] = (nibble < 10) ? (char) ('0' + nibble) : (char) ('a' + (nibble - 10));
            num >>>= 4;
        }

        int start = pos + 1;
        return new String(buf, start, 8 - start);
    }
}
