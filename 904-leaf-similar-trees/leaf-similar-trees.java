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
    private int[] leaves;
    private int leafCount;
    private int matchIdx;

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        leaves = new int[200];
        leafCount = 0;
        collectLeaves(root1);

        matchIdx = 0;
        return matchesLeaves(root2) && matchIdx == leafCount;
    }

    private void collectLeaves(TreeNode node) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            leaves[leafCount++] = node.val;
            return;
        }
        collectLeaves(node.left);
        collectLeaves(node.right);
    }

    private boolean matchesLeaves(TreeNode node) {
        if (node == null) {
            return true;
        }
        if (node.left == null && node.right == null) {
            return matchIdx < leafCount && leaves[matchIdx++] == node.val;
        }
        return matchesLeaves(node.left) && matchesLeaves(node.right);
    }
}