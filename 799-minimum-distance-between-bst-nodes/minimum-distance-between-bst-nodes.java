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
    public int minDiffInBST(TreeNode root) {
        int minDiff = Integer.MAX_VALUE;
        int prevVal = -1;
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left == null) {
                if (prevVal != -1) {
                    int diff = curr.val - prevVal;
                    if (diff < minDiff) {
                        minDiff = diff;
                    }
                }
                prevVal = curr.val;
                curr = curr.right;
            } else {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    int diff = curr.val - prevVal;
                    if (diff < minDiff) {
                        minDiff = diff;
                    }
                    prevVal = curr.val;
                    curr = curr.right;
                }
            }
        }

        return minDiff;
    }
}