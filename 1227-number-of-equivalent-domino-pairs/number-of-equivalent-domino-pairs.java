class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        int[] counts = new int[100];
        long pairs = 0L;

        for (int i = 0, n = dominoes.length; i < n; i++) {
            int[] d = dominoes[i];
            int a = d[0];
            int b = d[1];
            int key = (a <= b) ? (a * 10 + b) : (b * 10 + a);

            pairs += counts[key];
            counts[key]++;
        }

        return (int) pairs;
    }
}