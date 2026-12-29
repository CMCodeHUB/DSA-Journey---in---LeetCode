class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        int numEdges = edges.length;
        for (int i = 0; i < numEdges; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        for (int m = 1; m < totalMasks; m++) {
            dp[m] = Integer.MIN_VALUE;
        }
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            int curProfit = dp[mask];
            if (curProfit == Integer.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                int bitV = 1 << v;
                if ((mask & bitV) == 0) {
                    int req = prereq[v];
                    if ((mask & req) == req) {
                        int nextMask = mask | bitV;
                        int candidate = curProfit + pos * score[v];
                        if (candidate > dp[nextMask]) {
                            dp[nextMask] = candidate;
                        }
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
