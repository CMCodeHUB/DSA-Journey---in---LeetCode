class Solution {
    private static final int OFFSET = 10_000;
    private static final int BUCKETS = 20_001;

    public int findKthLargest(int[] nums, int k) {
        int[] freq = new int[BUCKETS];
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            freq[nums[i] + OFFSET]++;
        }

        int remaining = k;
        for (int idx = BUCKETS - 1; idx >= 0; idx--) {
            int count = freq[idx];
            if (count > 0) {
                if (remaining <= count) {
                    return idx - OFFSET;
                }
                remaining -= count;
            }
        }

        return -1;
    }
}
