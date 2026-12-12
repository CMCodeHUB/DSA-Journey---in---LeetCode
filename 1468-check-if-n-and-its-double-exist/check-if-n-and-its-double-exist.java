class Solution {
    private static final int OFFSET = 1000;
    private static final int RANGE = 2001;

    public boolean checkIfExist(int[] arr) {
        boolean[] seen = new boolean[RANGE];

        for (int i = 0, n = arr.length; i < n; i++) {
            int x = arr[i];

            int twice = x * 2;
            if (twice >= -OFFSET && twice <= OFFSET && seen[twice + OFFSET]) {
                return true;
            }

            if ((x & 1) == 0 && seen[(x / 2) + OFFSET]) {
                return true;
            }

            seen[x + OFFSET] = true;
        }

        return false;
    }
}