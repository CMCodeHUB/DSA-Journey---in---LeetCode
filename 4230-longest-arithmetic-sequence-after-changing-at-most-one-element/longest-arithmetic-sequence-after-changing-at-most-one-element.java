class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] preLen = new int[n];
        int[] preDiff = new int[n];
        int[] sufLen = new int[n];
        int[] sufDiff = new int[n];

        int best = 2;
        preLen[0] = 1;
        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];
            preDiff[i] = d;
            if (i >= 2 && d == preDiff[i - 1]) {
                preLen[i] = preLen[i - 1] + 1;
            } else {
                preLen[i] = 2;
            }
            if (preLen[i] > best) {
                best = preLen[i];
            }
        }

        sufLen[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];
            sufDiff[i] = d;
            if (i + 2 < n && d == sufDiff[i + 1]) {
                sufLen[i] = sufLen[i + 1] + 1;
            } else {
                sufLen[i] = 2;
            }
            if (sufLen[i] > best) {
                best = sufLen[i];
            }
        }

        if (1 + sufLen[1] > best) {
            best = 1 + sufLen[1];
        }
        if (preLen[n - 2] + 1 > best) {
            best = preLen[n - 2] + 1;
        }

        for (int i = 1; i < n - 1; i++) {
            int extLeft = preLen[i - 1] + 1;
            if (extLeft > best) {
                best = extLeft;
            }

            int extRight = sufLen[i + 1] + 1;
            if (extRight > best) {
                best = extRight;
            }

            int span = nums[i + 1] - nums[i - 1];
            if ((span & 1) == 0) {
                int step = span >> 1;
                int leftCount = (i - 1 == 0 || preDiff[i - 1] == step) ? preLen[i - 1] : 1;
                int rightCount = (i + 1 == n - 1 || sufDiff[i + 1] == step) ? sufLen[i + 1] : 1;
                int bridged = leftCount + 1 + rightCount;
                if (bridged > best) {
                    best = bridged;
                }
            }
        }

        return best;
    }
}
