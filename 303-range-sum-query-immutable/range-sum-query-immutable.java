class NumArray {
    private final int[] prefix;

    public NumArray(int[] nums) {
        int n = nums.length;
        int[] p = new int[n + 1];
        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
        }
        this.prefix = p;
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}