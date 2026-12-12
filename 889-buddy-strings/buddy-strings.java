class Solution {
    public boolean buddyStrings(String s, String goal) {
        int len = s.length();
        if (len != goal.length()) {
            return false;
        }

        if (s.equals(goal)) {
            int seenMask = 0;
            for (int i = 0; i < len; i++) {
                int bit = 1 << (s.charAt(i) - 'a');
                if ((seenMask & bit) != 0) {
                    return true;
                }
                seenMask |= bit;
            }
            return false;
        }

        int firstIdx = -1;
        int secondIdx = -1;
        int diffCount = 0;

        for (int i = 0; i < len; i++) {
            if (s.charAt(i) != goal.charAt(i)) {
                diffCount++;
                if (diffCount == 1) {
                    firstIdx = i;
                } else if (diffCount == 2) {
                    secondIdx = i;
                } else {
                    return false;
                }
            }
        }

        return diffCount == 2
                && s.charAt(firstIdx) == goal.charAt(secondIdx)
                && s.charAt(secondIdx) == goal.charAt(firstIdx);
    }
}