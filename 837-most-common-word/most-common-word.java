class Solution {
    private static final int MAX_WORDS = 500;

    public String mostCommonWord(String paragraph, String[] banned) {
        int len = paragraph.length();
        char[] buf = new char[len];
        int bufLen = 0;

        String[] words = new String[MAX_WORDS];
        int[] counts = new int[MAX_WORDS];
        boolean[] bannedFlags = new boolean[MAX_WORDS];
        int uniqueCount = 0;

        int bestIdx = -1;
        int bestCount = 0;

        for (int i = 0; i <= len; i++) {
            char ch = (i < len) ? paragraph.charAt(i) : ' ';
            if (ch >= 'A' && ch <= 'Z') {
                buf[bufLen++] = (char) (ch + 32);
            } else if (ch >= 'a' && ch <= 'z') {
                buf[bufLen++] = ch;
            } else if (bufLen > 0) {
                int found = indexOfToken(words, uniqueCount, buf, bufLen);
                if (found != -1) {
                    if (!bannedFlags[found]) {
                        int c = ++counts[found];
                        if (c > bestCount) {
                            bestCount = c;
                            bestIdx = found;
                        }
                    }
                } else {
                    String token = new String(buf, 0, bufLen);
                    boolean isBan = isBanned(banned, token);
                    words[uniqueCount] = token;
                    bannedFlags[uniqueCount] = isBan;
                    counts[uniqueCount] = 1;
                    if (!isBan && 1 > bestCount) {
                        bestCount = 1;
                        bestIdx = uniqueCount;
                    }
                    uniqueCount++;
                }
                bufLen = 0;
            }
        }

        return words[bestIdx];
    }

    private int indexOfToken(String[] words, int uniqueCount, char[] buf, int bufLen) {
        for (int k = 0; k < uniqueCount; k++) {
            String w = words[k];
            if (w.length() != bufLen) {
                continue;
            }
            boolean match = true;
            for (int j = 0; j < bufLen; j++) {
                if (w.charAt(j) != buf[j]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return k;
            }
        }
        return -1;
    }

    private boolean isBanned(String[] banned, String token) {
        for (int i = 0, bLen = banned.length; i < bLen; i++) {
            if (banned[i].equals(token)) {
                return true;
            }
        }
        return false;
    }
}