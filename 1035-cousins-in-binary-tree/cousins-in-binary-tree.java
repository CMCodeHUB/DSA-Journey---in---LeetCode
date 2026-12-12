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
    public boolean isCousins(TreeNode root, int x, int y) {
        if (root == null || root.val == x || root.val == y) {
            return false;
        }

        TreeNode[] queue = new TreeNode[100];
        int head = 0;
        int tail = 0;
        int depth = 0;

        int xDepth = -1;
        int yDepth = -1;
        int xParent = 0;
        int yParent = 0;

        queue[tail++] = root;

        while (head < tail) {
            int levelSize = tail - head;
            int childDepth = depth + 1;

            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = queue[head++];
                boolean foundXHere = false;
                boolean foundYHere = false;

                TreeNode left = curr.left;
                if (left != null) {
                    if (left.val == x) {
                        xDepth = childDepth;
                        xParent = curr.val;
                        foundXHere = true;
                    } else if (left.val == y) {
                        yDepth = childDepth;
                        yParent = curr.val;
                        foundYHere = true;
                    }
                    queue[tail++] = left;
                }

                TreeNode right = curr.right;
                if (right != null) {
                    if (right.val == x) {
                        if (foundYHere) {
                            return false;
                        }
                        xDepth = childDepth;
                        xParent = curr.val;
                    } else if (right.val == y) {
                        if (foundXHere) {
                            return false;
                        }
                        yDepth = childDepth;
                        yParent = curr.val;
                    }
                    queue[tail++] = right;
                }
            }

            if (xDepth != -1 || yDepth != -1) {
                return xDepth == yDepth && xParent != yParent;
            }

            depth = childDepth;
        }

        return false;
    }
}