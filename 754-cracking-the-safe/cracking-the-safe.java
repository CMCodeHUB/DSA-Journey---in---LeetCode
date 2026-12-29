class Solution {
    public String crackSafe(int n, int k) {
        int totalEdges = 1;
        for (int i = 0; i < n; i++) {
            totalEdges *= k;
        }

        int mod = 1;
        for (int i = 1; i < n; i++) {
            mod *= k;
        }

        int numNodes = (n > 1) ? mod : 1;
        byte[] visitedEdge = new byte[totalEdges];
        int[] nextDigit = new int[numNodes];

        int cap = totalEdges + 2;
        int[] nodeStack = new int[cap];
        int[] enterDigit = new int[cap];
        int top = 0;
        nodeStack[0] = 0;
        enterDigit[0] = -1;

        int outLen = totalEdges + n - 1;
        char[] out = new char[outLen];
        int writePos = 0;

        while (top >= 0) {
            int u = nodeStack[top];
            int d = nextDigit[u];

            if (d < k) {
                nextDigit[u] = d + 1;
                int edgeId = u * k + d;
                if (visitedEdge[edgeId] == 0) {
                    visitedEdge[edgeId] = 1;
                    int v = (n > 1) ? (edgeId % mod) : 0;
                    top++;
                    nodeStack[top] = v;
                    enterDigit[top] = d;
                }
            } else {
                int usedDigit = enterDigit[top];
                top--;
                if (usedDigit >= 0) {
                    out[writePos++] = (char) ('0' + usedDigit);
                }
            }
        }

        for (int i = 1; i < n; i++) {
            out[writePos++] = '0';
        }

        int left = 0;
        int right = outLen - 1;
        while (left < right) {
            char tmp = out[left];
            out[left] = out[right];
            out[right] = tmp;
            left++;
            right--;
        }

        return new String(out, 0, outLen);
    }
}
