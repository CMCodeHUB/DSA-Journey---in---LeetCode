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
    public List<Double> averageOfLevels(TreeNode root) {
        TreeNode[] queue = new TreeNode[10_000];
        double[] avgs = new double[10_000];

        int head = 0;
        int tail = 0;
        int levels = 0;

        queue[tail++] = root;

        while (head < tail) {
            int levelSize = tail - head;
            long sum = 0L;

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue[head++];
                sum += node.val;
                if (node.left != null) {
                    queue[tail++] = node.left;
                }
                if (node.right != null) {
                    queue[tail++] = node.right;
                }
            }

            avgs[levels++] = (double) sum / levelSize;
        }

        List<Double> result = new ArrayList<>(levels);
        for (int i = 0; i < levels; i++) {
            result.add(avgs[i]);
        }
        return result;
    }
}