import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        if (k < 1 || k > 9 || n < 1 || n > 45) {
            return result;
        }

        int minPossible = k * (k + 1) / 2;
        int maxPossible = k * 9 - k * (k - 1) / 2;
        if (n < minPossible || n > maxPossible) {
            return result;
        }

        int[] path = new int[k];
        dfs(1, 0, k, n, path, result);
        return result;
    }

    private static void dfs(int start, int depth, int k, int rem, int[] path, List<List<Integer>> result) {
        int need = k - depth;
        if (need == 0) {
            if (rem == 0) {
                List<Integer> combo = new ArrayList<>(k);
                for (int i = 0; i < k; i++) {
                    combo.add(path[i]);
                }
                result.add(combo);
            }
            return;
        }

        int avail = 9 - start + 1;
        if (need > avail || rem <= 0) {
            return;
        }

        int minSum = need * start + (need * (need - 1)) / 2;
        int maxSum = need * 9 - (need * (need - 1)) / 2;
        if (rem < minSum || rem > maxSum) {
            return;
        }

        int upper = 9 - need + 1;
        if (rem < upper) {
            upper = rem;
        }

        for (int d = start; d <= upper; d++) {
            path[depth] = d;
            dfs(d + 1, depth + 1, k, rem - d, path, result);
        }
    }
}
