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
    private int[] sorted;
    private int len;

    public boolean findTarget(TreeNode root, int k) {
        if (root == null || (root.left == null && root.right == null)) {
            return false;
        }

        sorted = new int[10_000];
        len = 0;
        inorder(root);

        int lo = 0;
        int hi = len - 1;
        while (lo < hi) {
            int sum = sorted[lo] + sorted[hi];
            if (sum == k) {
                return true;
            }
            if (sum < k) {
                lo++;
            } else {
                hi--;
            }
        }
        return false;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        sorted[len++] = node.val;
        inorder(node.right);
    }
}