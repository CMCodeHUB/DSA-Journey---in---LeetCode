class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if (source == destination) {
            return true;
        }

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0, len = edges.length; i < len; i++) {
            int[] edge = edges[i];
            union(parent, rank, edge[0], edge[1]);
        }

        return find(parent, source) == find(parent, destination);
    }

    private int find(int[] parent, int x) {
        int root = x;
        while (parent[root] != root) {
            root = parent[root];
        }
        while (parent[x] != root) {
            int next = parent[x];
            parent[x] = root;
            x = next;
        }
        return root;
    }

    private void union(int[] parent, int[] rank, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA == rootB) {
            return;
        }

        int rankA = rank[rootA];
        int rankB = rank[rootB];
        if (rankA < rankB) {
            parent[rootA] = rootB;
        } else if (rankA > rankB) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA] = rankA + 1;
        }
    }
}