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
    public int findSecondMinimumValue(TreeNode root) {
        if (root == null || root.left == null) {
            return -1;
        }
        long ans = dfs(root, root.val);
        return ans == Long.MAX_VALUE ? -1 : (int) ans;
    }

    private long dfs(TreeNode node, int minVal) {
        if (node == null) {
            return Long.MAX_VALUE;
        }
        if (node.val > minVal) {
            return node.val;
        }
        long left = dfs(node.left, minVal);
        long right = dfs(node.right, minVal);
        return left <= right ? left : right;
    }
}