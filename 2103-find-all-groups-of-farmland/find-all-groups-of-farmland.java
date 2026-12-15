class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        int maxGroups = m * n;
        int[] buf = new int[maxGroups * 4];
        int count = 0;

        for (int r = 0; r < m; r++) {
            int[] row = land[r];
            int[] above = (r > 0) ? land[r - 1] : null;

            for (int c = 0; c < n; c++) {
                if (row[c] == 1
                        && (above == null || above[c] == 0)
                        && (c == 0 || row[c - 1] == 0)) {
                    int r2 = r;
                    while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    int c2 = c;
                    while (c2 + 1 < n && row[c2 + 1] == 1) {
                        c2++;
                    }

                    int base = count * 4;
                    buf[base] = r;
                    buf[base + 1] = c;
                    buf[base + 2] = r2;
                    buf[base + 3] = c2;
                    count++;

                    for (int rr = r; rr <= r2; rr++) {
                        int[] targetRow = land[rr];
                        for (int cc = c; cc <= c2; cc++) {
                            targetRow[cc] = 0;
                        }
                    }
                }
            }
        }

        int[][] result = new int[count][4];
        for (int g = 0; g < count; g++) {
            int base = g * 4;
            int[] entry = result[g];
            entry[0] = buf[base];
            entry[1] = buf[base + 1];
            entry[2] = buf[base + 2];
            entry[3] = buf[base + 3];
        }

        return result;
    }
}