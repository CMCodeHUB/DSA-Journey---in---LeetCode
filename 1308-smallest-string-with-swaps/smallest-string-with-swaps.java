import java.util.List;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        if (n <= 1 || pairs.isEmpty()) {
            return s;
        }

        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // 1. Build connected components of swappable indices
        for (int i = 0, m = pairs.size(); i < m; i++) {
            List<Integer> pair = pairs.get(i);
            int rootA = find(parent, pair.get(0));
            int rootB = find(parent, pair.get(1));
            if (rootA != rootB) {
                if (size[rootA] < size[rootB]) {
                    parent[rootA] = rootB;
                    size[rootB] += size[rootA];
                } else {
                    parent[rootB] = rootA;
                    size[rootA] += size[rootB];
                }
            }
        }

        // 2. Tally lowercase letter frequencies per component root in flat primitive memory
        char[] chars = s.toCharArray();
        int[] counts = new int[n * 26];
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            parent[i] = root; // Full path compression for O(1) lookup in Pass 2
            counts[root * 26 + (chars[i] - 'a')]++;
        }

        // 3. Greedily place the smallest available letter of each index's component
        int[] nextChar = new int[n];
        for (int i = 0; i < n; i++) {
            int root = parent[i];
            int base = root * 26;
            int c = nextChar[root];
            while (counts[base + c] == 0) {
                c++;
            }
            nextChar[root] = c;
            counts[base + c]--;
            chars[i] = (char) ('a' + c);
        }

        return new String(chars);
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}