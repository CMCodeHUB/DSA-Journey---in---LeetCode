class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = i - v;
                if (l < 0) {
                    l = 0;
                }
                int r = i + v;
                if (r >= n) {
                    r = n - 1;
                }
                diff[l]++;
                diff[r + 1]--;
            }
        }

        byte[] covered = new byte[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            if (cur > 0) {
                covered[i] = 1;
            }
        }

        int added = 0;
        int i = 0;
        while (i < n) {
            if (covered[i] != 0) {
                i++;
                continue;
            }
            int pos = (i + 1 < n) ? (i + 1) : (n - 1);
            added++;
            i = pos + 2;
        }

        return added;
    }
}
