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
    private int currVal;
    private int currCount;
    private int maxCount;
    private int modeCount;
    private int writeIdx;
    private int[] modes;

    public int[] findMode(TreeNode root) {
        currCount = 0;
        maxCount = 0;
        modeCount = 0;
        modes = null;
        morrisInorder(root);

        modes = new int[modeCount];
        currCount = 0;
        writeIdx = 0;
        morrisInorder(root);

        return modes;
    }

    private void morrisInorder(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left == null) {
                visit(curr.val);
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
                    visit(curr.val);
                    curr = curr.right;
                }
            }
        }
    }

    private void visit(int val) {
        if (currCount == 0 || val != currVal) {
            currVal = val;
            currCount = 1;
        } else {
            currCount++;
        }

        if (modes == null) {
            if (currCount > maxCount) {
                maxCount = currCount;
                modeCount = 1;
            } else if (currCount == maxCount) {
                modeCount++;
            }
        } else if (currCount == maxCount) {
            modes[writeIdx++] = currVal;
        }
    }
}