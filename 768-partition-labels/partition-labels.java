import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> partitionLabels(String s) {
        int n = s.length();
        int[] lastPos = new int[26];

        for (int i = 0; i < n; i++) {
            lastPos[s.charAt(i) - 'a'] = i;
        }

        int[] sizes = new int[n];
        int partCount = 0;
        int start = 0;
        int end = 0;

        for (int i = 0; i < n; i++) {
            int charLast = lastPos[s.charAt(i) - 'a'];
            if (charLast > end) {
                end = charLast;
            }

            if (i == end) {
                sizes[partCount++] = end - start + 1;
                start = end + 1;
                end = start;
            }
        }

        List<Integer> result = new ArrayList<>(partCount);
        for (int p = 0; p < partCount; p++) {
            result.add(sizes[p]);
        }
        return result;
    }
}
