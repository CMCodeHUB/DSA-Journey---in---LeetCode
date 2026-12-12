class Solution {
    private static final int OFFSET = 100_000;
    private static final int BITS_SIZE = (200_001 + 31) >>> 5; // 6,251 ints (~25 KB)

    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        int maxEat = n >>> 1;
        int[] seen = new int[BITS_SIZE];
        int distinct = 0;

        for (int i = 0; i < n; i++) {
            int idx = candyType[i] + OFFSET;
            int word = idx >>> 5;
            int mask = 1 << (idx & 31);

            if ((seen[word] & mask) == 0) {
                seen[word] |= mask;
                distinct++;
                if (distinct == maxEat) {
                    return maxEat;
                }
            }
        }

        return distinct;
    }
}