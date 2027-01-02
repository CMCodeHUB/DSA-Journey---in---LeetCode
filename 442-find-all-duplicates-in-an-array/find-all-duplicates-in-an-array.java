import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int val = nums[i];
            if (val < 0) {
                val = -val;
            }
            int idx = val - 1;
            if (nums[idx] < 0) {
                ans.add(val);
            } else {
                nums[idx] = -nums[idx];
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                nums[i] = -nums[i];
            }
        }

        return ans;
    }
}
