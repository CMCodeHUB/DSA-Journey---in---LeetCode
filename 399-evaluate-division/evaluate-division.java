import java.util.List;

class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        int eLen = equations.size();
        int maxVars = eLen * 2;

        String[] vocab = new String[maxVars];
        int varCount = 0;

        int[] parent = new int[maxVars];
        double[] weight = new double[maxVars];
        for (int i = 0; i < maxVars; i++) {
            parent[i] = i;
            weight[i] = 1.0;
        }

        for (int i = 0; i < eLen; i++) {
            List<String> eq = equations.get(i);
            String a = eq.get(0);
            String b = eq.get(1);
            double ratio = values[i];

            int idA = getOrAdd(vocab, a, varCount);
            if (idA == varCount) {
                varCount++;
            }
            int idB = getOrAdd(vocab, b, varCount);
            if (idB == varCount) {
                varCount++;
            }

            union(parent, weight, idA, idB, ratio);
        }

        int qLen = queries.size();
        double[] ans = new double[qLen];

        for (int q = 0; q < qLen; q++) {
            List<String> query = queries.get(q);
            String c = query.get(0);
            String d = query.get(1);

            int idC = findId(vocab, c, varCount);
            int idD = findId(vocab, d, varCount);
            if (idC < 0 || idD < 0) {
                ans[q] = -1.0;
                continue;
            }

            int rootC = findRoot(parent, weight, idC);
            int rootD = findRoot(parent, weight, idD);
            if (rootC != rootD) {
                ans[q] = -1.0;
            } else {
                ans[q] = weight[idC] / weight[idD];
            }
        }

        return ans;
    }

    private static int findId(String[] vocab, String target, int count) {
        for (int i = 0; i < count; i++) {
            if (vocab[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    private static int getOrAdd(String[] vocab, String target, int count) {
        int existing = findId(vocab, target, count);
        if (existing >= 0) {
            return existing;
        }
        vocab[count] = target;
        return count;
    }

    private static int findRoot(int[] parent, double[] weight, int x) {
        int p = parent[x];
        if (p == x) {
            return x;
        }
        int root = findRoot(parent, weight, p);
        weight[x] *= weight[p];
        parent[x] = root;
        return root;
    }

    private static void union(int[] parent, double[] weight, int a, int b, double aOverB) {
        int rootA = findRoot(parent, weight, a);
        int rootB = findRoot(parent, weight, b);
        if (rootA == rootB) {
            return;
        }
        parent[rootA] = rootB;
        weight[rootA] = aOverB * (weight[b] / weight[a]);
    }
}
