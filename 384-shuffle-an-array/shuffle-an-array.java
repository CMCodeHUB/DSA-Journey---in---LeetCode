class Solution {
    private final int[] original;
    private final int[] current;
    private final int n;
    private long state;

    public Solution(int[] nums) {
        this.n = nums.length;
        this.original = new int[n];
        this.current = new int[n];
        for (int i = 0; i < n; i++) {
            this.original[i] = nums[i];
            this.current[i] = nums[i];
        }
        long seed = System.nanoTime() ^ (n * 0x9E3779B97F4A7C15L);
        this.state = (seed == 0L) ? 0x2545F4914F6CDD1DL : seed;
    }

    public int[] reset() {
        for (int i = 0; i < n; i++) {
            current[i] = original[i];
        }
        return current;
    }

    public int[] shuffle() {
        for (int i = 0; i < n; i++) {
            current[i] = original[i];
        }
        for (int i = n - 1; i > 0; i--) {
            int j = nextBound(i + 1);
            int tmp = current[i];
            current[i] = current[j];
            current[j] = tmp;
        }
        return current;
    }

    private int nextBound(int bound) {
        long x = state;
        x ^= (x >>> 12);
        x ^= (x << 25);
        x ^= (x >>> 27);
        state = x;
        long unsignedMix = (x * 0x2545F4914F6CDD1DL) >>> 1;
        return (int) (unsignedMix % bound);
    }
}
