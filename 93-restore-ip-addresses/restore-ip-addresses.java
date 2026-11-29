import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        int n = s.length();
        if (n < 4 || n > 12) {
            return Collections.emptyList();
        }

        char[] digits = s.toCharArray();
        char[] buf = new char[n + 3];
        List<String> result = new ArrayList<>();

        int i1Min = Math.max(1, n - 9);
        int i1Max = Math.min(3, n - 3);

        for (int i1 = i1Min; i1 <= i1Max; i1++) {
            if (!isValidOctet(digits, 0, i1)) {
                continue;
            }

            int i2Min = Math.max(i1 + 1, n - 6);
            int i2Max = Math.min(i1 + 3, n - 2);

            for (int i2 = i2Min; i2 <= i2Max; i2++) {
                if (!isValidOctet(digits, i1, i2)) {
                    continue;
                }

                int i3Min = Math.max(i2 + 1, n - 3);
                int i3Max = Math.min(i2 + 3, n - 1);

                for (int i3 = i3Min; i3 <= i3Max; i3++) {
                    if (isValidOctet(digits, i2, i3) && isValidOctet(digits, i3, n)) {
                        result.add(formatIp(digits, buf, i1, i2, i3, n));
                    }
                }
            }
        }

        return result;
    }

    private boolean isValidOctet(char[] digits, int start, int end) {
        int len = end - start;
        if (len > 1 && digits[start] == '0') {
            return false;
        }
        int val = 0;
        for (int i = start; i < end; i++) {
            val = val * 10 + (digits[i] - '0');
        }
        return val <= 255;
    }

    private String formatIp(char[] digits, char[] buf, int i1, int i2, int i3, int n) {
        int pos = 0;
        for (int i = 0; i < i1; i++) buf[pos++] = digits[i];
        buf[pos++] = '.';
        for (int i = i1; i < i2; i++) buf[pos++] = digits[i];
        buf[pos++] = '.';
        for (int i = i2; i < i3; i++) buf[pos++] = digits[i];
        buf[pos++] = '.';
        for (int i = i3; i < n; i++) buf[pos++] = digits[i];
        return new String(buf);
    }
}