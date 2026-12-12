/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        return find(original, cloned, target);
    }

    private TreeNode find(TreeNode origNode, TreeNode cloneNode, TreeNode target) {
        if (origNode == null) {
            return null;
        }
        if (origNode == target) {
            return cloneNode;
        }
        TreeNode leftMatch = find(origNode.left, cloneNode.left, target);
        if (leftMatch != null) {
            return leftMatch;
        }
        return find(origNode.right, cloneNode.right, target);
    }
}