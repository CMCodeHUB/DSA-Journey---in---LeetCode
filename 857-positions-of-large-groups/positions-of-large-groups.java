import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = s.length();
        int i = 0;

        while (i < n) {
            int start = i;
            char ch = s.charAt(start);
            while (i < n && s.charAt(i) == ch) {
                i++;
            }
            int end = i - 1;
            if (end - start >= 2) {
                List<Integer> interval = new ArrayList<>(2);
                interval.add(start);
                interval.add(end);
                ans.add(interval);
            }
        }

        return ans;
    }
}
