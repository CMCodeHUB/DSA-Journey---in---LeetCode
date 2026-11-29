class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int q = requests.length;
        boolean[] result = new boolean[q];

        for (int j = 0; j < q; j++) {
            int rootU = find(parent, requests[j][0]);
            int rootV = find(parent, requests[j][1]);

            if (rootU == rootV) {
                result[j] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int rx = find(parent, res[0]);
                int ry = find(parent, res[1]);

                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                if (size[rootU] < size[rootV]) {
                    parent[rootU] = rootV;
                    size[rootV] += size[rootU];
                } else {
                    parent[rootV] = rootU;
                    size[rootU] += size[rootV];
                }
                result[j] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}