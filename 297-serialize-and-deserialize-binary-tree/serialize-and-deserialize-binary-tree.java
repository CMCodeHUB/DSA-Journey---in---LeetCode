/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    private static final int MAX_NODES = 10005;
    private static final int BUF_CAP = 80000;

    public String serialize(TreeNode root) {
        if (root == null) {
            return "";
        }

        TreeNode[] stack = new TreeNode[MAX_NODES];
        int top = 0;
        stack[top++] = root;

        char[] buf = new char[BUF_CAP];
        int len = 0;

        while (top > 0) {
            TreeNode curr = stack[--top];
            int mask = 0;
            if (curr.left != null) {
                mask |= 1;
            }
            if (curr.right != null) {
                mask |= 2;
            }

            len = appendInt(buf, len, curr.val);
            buf[len++] = ',';
            buf[len++] = (char) ('0' + mask);
            buf[len++] = ';';

            if (curr.right != null) {
                stack[top++] = curr.right;
            }
            if (curr.left != null) {
                stack[top++] = curr.left;
            }
        }

        return new String(buf, 0, len);
    }

    public TreeNode deserialize(String data) {
        int n = data.length();
        if (n == 0) {
            return null;
        }

        TreeNode[] parentStack = new TreeNode[MAX_NODES];
        int[] needMaskStack = new int[MAX_NODES];
        int top = 0;

        TreeNode root = null;
        int idx = 0;

        while (idx < n) {
            int sign = 1;
            if (data.charAt(idx) == '-') {
                sign = -1;
                idx++;
            }

            int val = 0;
            while (idx < n && data.charAt(idx) != ',') {
                val = val * 10 + (data.charAt(idx) - '0');
                idx++;
            }
            val *= sign;

            // Skip ','
            idx++;
            int mask = data.charAt(idx) - '0';
            // Skip mask and ';'
            idx += 2;

            TreeNode node = new TreeNode(val);

            if (root == null) {
                root = node;
            } else {
                while (top > 0 && needMaskStack[top - 1] == 0) {
                    top--;
                }
                TreeNode parent = parentStack[top - 1];
                int need = needMaskStack[top - 1];

                if ((need & 1) != 0) {
                    parent.left = node;
                    needMaskStack[top - 1] = need & ~1;
                } else if ((need & 2) != 0) {
                    parent.right = node;
                    needMaskStack[top - 1] = need & ~2;
                }

                if (needMaskStack[top - 1] == 0) {
                    top--;
                }
            }

            if (mask != 0) {
                parentStack[top] = node;
                needMaskStack[top] = mask;
                top++;
            }
        }

        return root;
    }

    private static int appendInt(char[] buf, int pos, int val) {
        if (val == 0) {
            buf[pos++] = '0';
            return pos;
        }
        int x = val;
        if (x < 0) {
            buf[pos++] = '-';
            x = -x;
        }
        int start = pos;
        while (x > 0) {
            buf[pos++] = (char) ('0' + (x % 10));
            x /= 10;
        }
        int end = pos - 1;
        while (start < end) {
            char tmp = buf[start];
            buf[start] = buf[end];
            buf[end] = tmp;
            start++;
            end--;
        }
        return pos;
    }
}
