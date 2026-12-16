class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftRun = new int[n];
        int[] rightRun = new int[n];

        leftRun[0] = 1;
        int best = 1;
        for (int i = 1; i < n; i++) {
            leftRun[i] = (nums[i - 1] <= nums[i]) ? (leftRun[i - 1] + 1) : 1;
            if (leftRun[i] > best) {
                best = leftRun[i];
            }
        }

        rightRun[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            rightRun[i] = (nums[i] <= nums[i + 1]) ? (rightRun[i + 1] + 1) : 1;
        }

        if (1 + rightRun[1] > best) {
            best = 1 + rightRun[1];
        }
        if (leftRun[n - 2] + 1 > best) {
            best = leftRun[n - 2] + 1;
        }

        for (int i = 1; i < n - 1; i++) {
            int extendLeft = leftRun[i - 1] + 1;
            if (extendLeft > best) {
                best = extendLeft;
            }

            int extendRight = rightRun[i + 1] + 1;
            if (extendRight > best) {
                best = extendRight;
            }

            if (nums[i - 1] <= nums[i + 1]) {
                int merged = leftRun[i - 1] + 1 + rightRun[i + 1];
                if (merged > best) {
                    best = merged;
                }
            }
        }

        return best;
    }
}
