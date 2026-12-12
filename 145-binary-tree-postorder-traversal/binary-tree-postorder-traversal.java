import java.util.ArrayList;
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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        TreeNode dummy = new TreeNode(0, root, null);
        TreeNode curr = dummy;

        while (curr != null) {
            if (curr.left == null) {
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
                    emitReversePath(curr.left, pred, res);
                    curr = curr.right;
                }
            }
        }

        return res;
    }

    private void emitReversePath(TreeNode from, TreeNode to, List<Integer> res) {
        reverseRightSpine(from, to);
        TreeNode node = to;
        while (true) {
            res.add(node.val);
            if (node == from) {
                break;
            }
            node = node.right;
        }
        reverseRightSpine(to, from);
    }

    private void reverseRightSpine(TreeNode from, TreeNode to) {
        if (from == to) {
            return;
        }
        TreeNode prev = from;
        TreeNode curr = from.right;
        while (prev != to) {
            TreeNode next = curr.right;
            curr.right = prev;
            prev = curr;
            curr = next;
        }
    }
}