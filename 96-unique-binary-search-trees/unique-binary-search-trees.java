class Solution {
    public int numTrees(int n) {
        long c = 1L;
        for (int i = 0; i < n; i++) {
            c = c * 2L * (2L * i + 1L) / (i + 2L);
        }
        return (int) c;
    }
}