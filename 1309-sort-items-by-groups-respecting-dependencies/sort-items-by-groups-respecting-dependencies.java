import java.util.Arrays;
import java.util.List;

class Solution {
    private static final int[] EMPTY = new int[0];

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign each ungrouped item (-1) its own unique virtual group ID >= m
        int totalGroups = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            itemGroup[i] = (group[i] == -1) ? totalGroups++ : group[i];
        }

        // Count total dependency edges for exact-sized CSR arrays
        int edgeCount = 0;
        for (int i = 0; i < n; i++) {
            edgeCount += beforeItems.get(i).size();
        }

        // 2. Build Flat CSR graphs for both Items and Groups simultaneously
        int[] itemHead = new int[n];
        Arrays.fill(itemHead, -1);
        int[] itemTo = new int[edgeCount];
        int[] itemNext = new int[edgeCount];
        int[] itemInDeg = new int[n];
        int itemEdgePtr = 0;

        int[] groupHead = new int[totalGroups];
        Arrays.fill(groupHead, -1);
        int[] groupTo = new int[edgeCount];
        int[] groupNext = new int[edgeCount];
        int[] groupInDeg = new int[totalGroups];
        int groupEdgePtr = 0;

        for (int curr = 0; curr < n; curr++) {
            List<Integer> prereqs = beforeItems.get(curr);
            int gCurr = itemGroup[curr];

            for (int j = 0, len = prereqs.size(); j < len; j++) {
                int prev = prereqs.get(j);

                // Item edge: prev -> curr
                itemTo[itemEdgePtr] = curr;
                itemNext[itemEdgePtr] = itemHead[prev];
                itemHead[prev] = itemEdgePtr++;
                itemInDeg[curr]++;

                // Group edge: gPrev -> gCurr (only across distinct groups)
                int gPrev = itemGroup[prev];
                if (gPrev != gCurr) {
                    groupTo[groupEdgePtr] = gCurr;
                    groupNext[groupEdgePtr] = groupHead[gPrev];
                    groupHead[gPrev] = groupEdgePtr++;
                    groupInDeg[gCurr]++;
                }
            }
        }

        int[] queue = new int[Math.max(n, totalGroups)];

        // 3. Topological sort of all items
        int[] itemOrder = new int[n];
        if (!topoSort(n, itemHead, itemTo, itemNext, itemInDeg, queue, itemOrder)) {
            return EMPTY;
        }

        // 4. Topological sort of all groups
        int[] groupOrder = new int[totalGroups];
        if (!topoSort(totalGroups, groupHead, groupTo, groupNext, groupInDeg, queue, groupOrder)) {
            return EMPTY;
        }

        // 5. Bucket items by group via prefix-sum offsets while preserving relative itemOrder
        int[] groupSize = new int[totalGroups];
        for (int i = 0; i < n; i++) {
            groupSize[itemGroup[i]]++;
        }

        int[] groupOffset = new int[totalGroups];
        int running = 0;
        for (int g = 0; g < totalGroups; g++) {
            groupOffset[g] = running;
            running += groupSize[g];
        }

        int[] groupedItems = new int[n];
        for (int i = 0; i < n; i++) {
            int item = itemOrder[i];
            int g = itemGroup[item];
            groupedItems[groupOffset[g]++] = item;
        }

        // 6. Materialize primitive int[] result following valid groupOrder
        int[] result = new int[n];
        int resIdx = 0;
        for (int i = 0; i < totalGroups; i++) {
            int g = groupOrder[i];
            int end = groupOffset[g];
            int start = end - groupSize[g];
            for (int pos = start; pos < end; pos++) {
                result[resIdx++] = groupedItems[pos];
            }
        }

        return result;
    }

    private boolean topoSort(
            int nodeCount,
            int[] head,
            int[] to,
            int[] next,
            int[] inDeg,
            int[] queue,
            int[] order) {
        int qHead = 0;
        int qTail = 0;

        for (int i = 0; i < nodeCount; i++) {
            if (inDeg[i] == 0) {
                queue[qTail++] = i;
            }
        }

        int count = 0;
        while (qHead < qTail) {
            int u = queue[qHead++];
            order[count++] = u;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (--inDeg[v] == 0) {
                    queue[qTail++] = v;
                }
            }
        }

        return count == nodeCount;
    }
}