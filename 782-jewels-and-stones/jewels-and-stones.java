class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        long jewelMask = 0L;
        int jLen = jewels.length();
        for (int i = 0; i < jLen; i++) {
            int shift = jewels.charAt(i) - 'A';
            jewelMask |= (1L << shift);
        }

        int count = 0;
        int sLen = stones.length();
        for (int i = 0; i < sLen; i++) {
            int shift = stones.charAt(i) - 'A';
            if (shift >= 0 && shift < 64 && ((jewelMask >>> shift) & 1L) != 0L) {
                count++;
            }
        }

        return count;
    }
}
