class Solution {
    private static final int MAX_DIGIT_SUM = 36;

    public int countLargestGroup(int n) {
        int[] counts = new int[MAX_DIGIT_SUM + 1];

        for (int x = 1; x <= n; x++) {
            int sum = 0;
            for (int cur = x; cur > 0; cur /= 10) {
                sum += cur % 10;
            }
            counts[sum]++;
        }

        int maxSize = 0;
        int largestGroups = 0;

        for (int s = 1; s <= MAX_DIGIT_SUM; s++) {
            int size = counts[s];
            if (size > maxSize) {
                maxSize = size;
                largestGroups = 1;
            } else if (size == maxSize && size > 0) {
                largestGroups++;
            }
        }

        return largestGroups;
    }
}