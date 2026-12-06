import java.util.Arrays;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;

        
        int[] coords = new int[2 * m];
        for (int i = 0; i < m; i++) {
            coords[2 * i] = pairs[i][0];
            coords[2 * i + 1] = pairs[i][1];
        }
        Arrays.sort(coords);

        int vCount = 0;
        for (int i = 0; i < 2 * m; i++) {
            if (i == 0 || coords[i] != coords[i - 1]) {
                coords[vCount++] = coords[i];
            }
        }

        
        int[] head = new int[vCount];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] next = new int[m];
        int[] netDeg = new int[vCount];

        for (int i = 0; i < m; i++) {
            int u = Arrays.binarySearch(coords, 0, vCount, pairs[i][0]);
            int v = Arrays.binarySearch(coords, 0, vCount, pairs[i][1]);

            to[i] = v;
            next[i] = head[u];
            head[u] = i;

            netDeg[u]++;
            netDeg[v]--;
        }

    
        int startNode = Arrays.binarySearch(coords, 0, vCount, pairs[0][0]);
        for (int u = 0; u < vCount; u++) {
            if (netDeg[u] == 1) {
                startNode = u;
                break;
            }
        }

        
        int[] stack = new int[m + 1];
        int top = 0;
        stack[0] = startNode;

        int[] eulerPath = new int[m + 1];
        int writeIdx = m;

        while (top >= 0) {
            int u = stack[top];
            int edge = head[u];
            if (edge != -1) {
                head[u] = next[edge]; 
                stack[++top] = to[edge];
            } else {
                eulerPath[writeIdx--] = u;
                top--;
            }
        }

        
        for (int i = 0; i < m; i++) {
            pairs[i][0] = coords[eulerPath[i]];
            pairs[i][1] = coords[eulerPath[i + 1]];
        }

        return pairs;
    }
}