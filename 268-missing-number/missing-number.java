class Solution {
    public int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0, len = nums.length; i < len; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }
}