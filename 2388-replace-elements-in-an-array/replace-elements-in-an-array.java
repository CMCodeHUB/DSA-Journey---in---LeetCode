class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        int maxVal = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] > maxVal) {
                maxVal = nums[i];
            }
        }
        for (int i = 0; i < m; i++) {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            if (oldVal > maxVal) {
                maxVal = oldVal;
            }
            if (newVal > maxVal) {
                maxVal = newVal;
            }
        }

        int[] pos = new int[maxVal + 1];
        for (int i = 0; i < n; i++) {
            pos[nums[i]] = i;
        }

        for (int i = 0; i < m; i++) {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            int idx = pos[oldVal];
            nums[idx] = newVal;
            pos[newVal] = idx;
        }

        return nums;
    }
}