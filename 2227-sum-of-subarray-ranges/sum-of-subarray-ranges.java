class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        if (n <= 1) {
            return 0L;
        }

        int[] stack = new int[n];
        long sumMin = 0L;
        int top = 0;

        for (int i = 0; i <= n; i++) {
            int cur = (i < n) ? nums[i] : Integer.MIN_VALUE;
            while (top > 0 && (i == n || nums[stack[top - 1]] >= cur)) {
                int mid = stack[--top];
                int left = (top > 0) ? stack[top - 1] : -1;
                long leftCount = mid - left;
                long rightCount = i - mid;
                sumMin += (long) nums[mid] * leftCount * rightCount;
            }
            if (i < n) {
                stack[top++] = i;
            }
        }

        long sumMax = 0L;
        top = 0;

        for (int i = 0; i <= n; i++) {
            int cur = (i < n) ? nums[i] : Integer.MAX_VALUE;
            while (top > 0 && (i == n || nums[stack[top - 1]] <= cur)) {
                int mid = stack[--top];
                int left = (top > 0) ? stack[top - 1] : -1;
                long leftCount = mid - left;
                long rightCount = i - mid;
                sumMax += (long) nums[mid] * leftCount * rightCount;
            }
            if (i < n) {
                stack[top++] = i;
            }
        }

        return sumMax - sumMin;
    }
}
