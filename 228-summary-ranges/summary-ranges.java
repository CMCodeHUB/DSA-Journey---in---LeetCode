import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        int n = nums.length;
        List<String> ranges = new ArrayList<>(n);
        if (n == 0) {
            return ranges;
        }

        int i = 0;
        while (i < n) {
            int start = nums[i];
            while (i + 1 < n && ((long) nums[i + 1] - (long) nums[i]) == 1L) {
                i++;
            }
            int end = nums[i];

            if (start == end) {
                ranges.add(Integer.toString(start));
            } else {
                ranges.add(formatRange(start, end));
            }
            i++;
        }

        return ranges;
    }

    private static String formatRange(int start, int end) {
        String a = Integer.toString(start);
        String b = Integer.toString(end);
        int lenA = a.length();
        int lenB = b.length();
        char[] buf = new char[lenA + 2 + lenB];

        a.getChars(0, lenA, buf, 0);
        buf[lenA] = '-';
        buf[lenA + 1] = '>';
        b.getChars(0, lenB, buf, lenA + 2);

        return new String(buf);
    }
}