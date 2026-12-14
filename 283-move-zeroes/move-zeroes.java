class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int write = 0;

        for (int read = 0; read < n; read++) {
            int val = nums[read];
            if (val != 0) {
                nums[write++] = val;
            }
        }

        for (int k = write; k < n; k++) {
            nums[k] = 0;
        }
    }
}