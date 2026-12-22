import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int POOL_CAP = 200_000;

    public List<Integer> diffWaysToCompute(String expression) {
        int n = expression.length();
        int[] nums = new int[(n + 1) / 2 + 1];
        char[] ops = new char[n / 2 + 1];

        int numCount = 0;
        int opCount = 0;
        int cur = 0;
        boolean hasNum = false;

        for (int i = 0; i < n; i++) {
            char ch = expression.charAt(i);
            if (ch >= '0' && ch <= '9') {
                cur = cur * 10 + (ch - '0');
                hasNum = true;
            } else {
                if (hasNum) {
                    nums[numCount++] = cur;
                    cur = 0;
                    hasNum = false;
                }
                ops[opCount++] = ch;
            }
        }
        if (hasNum) {
            nums[numCount++] = cur;
        }

        int m = numCount;
        int totalCells = m * m;
        byte[] done = new byte[totalCells];
        int[] startIdx = new int[totalCells];
        int[] len = new int[totalCells];
        int[] pool = new int[POOL_CAP];
        int[] poolCursor = new int[1];

        evalRange(0, m - 1, m, nums, ops, done, startIdx, len, pool, poolCursor);

        int root = m - 1;
        int ansLen = len[root];
        int ansStart = startIdx[root];
        List<Integer> ans = new ArrayList<>(ansLen);
        for (int i = 0; i < ansLen; i++) {
            ans.add(pool[ansStart + i]);
        }
        return ans;
    }

    private static void evalRange(
            int l,
            int r,
            int m,
            int[] nums,
            char[] ops,
            byte[] done,
            int[] startIdx,
            int[] len,
            int[] pool,
            int[] poolCursor) {
        int id = l * m + r;
        if (done[id] != 0) {
            return;
        }

        if (l == r) {
            int base = poolCursor[0];
            if (base < POOL_CAP) {
                pool[base] = nums[l];
                poolCursor[0] = base + 1;
                startIdx[id] = base;
                len[id] = 1;
            } else {
                startIdx[id] = base;
                len[id] = 0;
            }
            done[id] = 1;
            return;
        }

        for (int k = l; k < r; k++) {
            evalRange(l, k, m, nums, ops, done, startIdx, len, pool, poolCursor);
            evalRange(k + 1, r, m, nums, ops, done, startIdx, len, pool, poolCursor);
        }

        int base = poolCursor[0];
        int count = 0;

        for (int k = l; k < r; k++) {
            int leftId = l * m + k;
            int rightId = (k + 1) * m + r;
            int lStart = startIdx[leftId];
            int lLen = len[leftId];
            int rStart = startIdx[rightId];
            int rLen = len[rightId];
            char op = ops[k];

            for (int i = 0; i < lLen; i++) {
                int a = pool[lStart + i];
                for (int j = 0; j < rLen; j++) {
                    int b = pool[rStart + j];
                    int val = (op == '+') ? (a + b) : (op == '-') ? (a - b) : (a * b);
                    if (base + count < POOL_CAP) {
                        pool[base + count] = val;
                        count++;
                    }
                }
            }
        }

        poolCursor[0] = base + count;
        startIdx[id] = base;
        len[id] = count;
        done[id] = 1;
    }
}
