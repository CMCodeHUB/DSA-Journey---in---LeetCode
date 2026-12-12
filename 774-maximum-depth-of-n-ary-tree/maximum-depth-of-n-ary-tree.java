import java.util.List;

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }

        int maxChildDepth = 0;
        List<Node> children = root.children;
        if (children != null) {
            for (int i = 0, size = children.size(); i < size; i++) {
                int childDepth = maxDepth(children.get(i));
                if (childDepth > maxChildDepth) {
                    maxChildDepth = childDepth;
                }
            }
        }

        return 1 + maxChildDepth;
    }
}