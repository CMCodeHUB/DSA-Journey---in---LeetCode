class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0L;
        long max2 = 0L;

        for (int i = 0, n = nums.length; i < n; i++) {
            long abs = nums[i];
            if (abs < 0L) {
                abs = -abs;
            }

            if (abs >= max1) {
                max2 = max1;
                max1 = abs;
            } else if (abs > max2) {
                max2 = abs;
            }
        }

        return max1 * max2 * 100_000L;
    }
}