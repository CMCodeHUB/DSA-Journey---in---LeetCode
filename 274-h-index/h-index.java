class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] count = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int c = citations[i];
            if (c >= n) {
                count[n]++;
            } else {
                count[c]++;
            }
        }

        int papersAtLeastH = 0;
        for (int h = n; h >= 0; h--) {
            papersAtLeastH += count[h];
            if (papersAtLeastH >= h) {
                return h;
            }
        }

        return 0;
    }
}
