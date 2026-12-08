class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0L;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        long prefixSum = 0L;
        long minDiff = Long.MAX_VALUE;
        int bestIdx = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long leftAvg = prefixSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0L : (totalSum - prefixSum) / (n - i - 1);
            long diff = leftAvg >= rightAvg ? (leftAvg - rightAvg) : (rightAvg - leftAvg);

            if (diff < minDiff) {
                minDiff = diff;
                bestIdx = i;
                if (diff == 0L) {
                    return i;
                }
            }
        }

        return bestIdx;
    }
}