class Solution {
    private static final int MAX_EMAIL_LEN = 100;

    public int numUniqueEmails(String[] emails) {
        int n = emails.length;
        String[] seen = new String[n];
        int uniqueCount = 0;
        char[] buf = new char[MAX_EMAIL_LEN];

        for (int i = 0; i < n; i++) {
            String email = emails[i];
            int len = email.length();
            int outLen = 0;
            boolean seenAt = false;
            boolean ignorePlus = false;

            for (int j = 0; j < len; j++) {
                char ch = email.charAt(j);
                if (!seenAt) {
                    if (ch == '@') {
                        seenAt = true;
                        buf[outLen++] = '@';
                    } else if (ch == '+') {
                        ignorePlus = true;
                    } else if (!ignorePlus && ch != '.') {
                        buf[outLen++] = ch;
                    }
                } else {
                    buf[outLen++] = ch;
                }
            }

            if (!containsBuf(seen, uniqueCount, buf, outLen)) {
                seen[uniqueCount++] = new String(buf, 0, outLen);
            }
        }

        return uniqueCount;
    }

    private boolean containsBuf(String[] seen, int uniqueCount, char[] buf, int outLen) {
        for (int k = 0; k < uniqueCount; k++) {
            String s = seen[k];
            if (s.length() != outLen) {
                continue;
            }
            boolean match = true;
            for (int idx = 0; idx < outLen; idx++) {
                if (s.charAt(idx) != buf[idx]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }
}