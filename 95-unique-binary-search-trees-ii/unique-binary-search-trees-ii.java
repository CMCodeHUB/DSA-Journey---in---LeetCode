import java.util.Arrays;
import java.util.List;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private static final TreeNode[] EMPTY_RANGE = new TreeNode[] { null };

    public List<TreeNode> generateTrees(int n) {
        // 1. Precompute Catalan numbers C[0..n] for exact array sizing
        int[] catalan = new int[n + 1];
        catalan[0] = 1;
        for (int len = 1; len <= n; len++) {
            int sum = 0;
            for (int root = 0; root < len; root++) {
                sum += catalan[root] * catalan[len - 1 - root];
            }
            catalan[len] = sum;
        }

        // 2. Initialize dp[lo][hi] table; empty intervals [lo, lo - 1] share EMPTY_RANGE
        TreeNode[][][] dp = new TreeNode[n + 2][n + 2][];
        for (int i = 1; i <= n + 1; i++) {
            dp[i][i - 1] = EMPTY_RANGE;
        }

        // 3. Build structurally unique BSTs bottom-up by interval length
        for (int len = 1; len <= n; len++) {
            int count = catalan[len];
            for (int lo = 1; lo + len - 1 <= n; lo++) {
                int hi = lo + len - 1;
                TreeNode[] roots = new TreeNode[count];
                int idx = 0;

                for (int val = lo; val <= hi; val++) {
                    TreeNode[] leftTrees = dp[lo][val - 1];
                    TreeNode[] rightTrees = dp[val + 1][hi];

                    for (TreeNode left : leftTrees) {
                        for (TreeNode right : rightTrees) {
                            roots[idx++] = new TreeNode(val, left, right);
                        }
                    }
                }

                dp[lo][hi] = roots;
            }
        }

        return Arrays.asList(dp[1][n]);
    }
}