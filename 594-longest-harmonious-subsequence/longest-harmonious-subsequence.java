import java.util.Arrays;

class Solution {
    public int findLHS(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return 0;
        }

        Arrays.sort(nums);

        int best = 0;
        int prevVal = nums[0];
        int prevCount = 0;
        int currVal = nums[0];
        int currCount = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i];
            if (val == currVal) {
                currCount++;
            } else {
                if (prevCount > 0 && (long) currVal - prevVal == 1L) {
                    int total = prevCount + currCount;
                    if (total > best) {
                        best = total;
                    }
                }
                prevVal = currVal;
                prevCount = currCount;
                currVal = val;
                currCount = 1;
            }
        }

        if (prevCount > 0 && (long) currVal - prevVal == 1L) {
            int total = prevCount + currCount;
            if (total > best) {
                best = total;
            }
        }

        return best;
    }
}