import java.util.Arrays;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums2.length;
        int n = nums1.length;

        int[] nextGreater = new int[10001];
        Arrays.fill(nextGreater, -1);

        int[] stack = new int[m];
        int top = 0;

        for (int j = 0; j < m; j++) {
            int curr = nums2[j];
            while (top > 0 && curr > stack[top - 1]) {
                nextGreater[stack[--top]] = curr;
            }
            stack[top++] = curr;
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = nextGreater[nums1[i]];
        }

        return ans;
    }
}