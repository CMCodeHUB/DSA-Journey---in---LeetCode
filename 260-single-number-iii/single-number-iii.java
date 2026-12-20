class Solution {
    public int[] singleNumber(int[] nums) {
        int xorSum = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            xorSum ^= nums[i];
        }

        int diffBit = xorSum & -xorSum;
        int first = 0;
        int second = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i];
            if ((val & diffBit) == 0) {
                first ^= val;
            } else {
                second ^= val;
            }
        }

        return new int[]{first, second};
    }
}

