class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int distinct = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        if (distinct <= k) {
            return 0;
        }

        int[] buckets = new int[n + 1];
        for (int c = 0; c < 26; c++) {
            if (freq[c] > 0) {
                buckets[freq[c]]++;
            }
        }

        int toRemove = distinct - k;
        int deletions = 0;

        for (int f = 1; f <= n && toRemove > 0; f++) {
            int countAtFreq = buckets[f];
            if (countAtFreq > 0) {
                int take = (countAtFreq < toRemove) ? countAtFreq : toRemove;
                deletions += take * f;
                toRemove -= take;
            }
        }

        return deletions;
    }
}
