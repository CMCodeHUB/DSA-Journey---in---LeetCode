class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        int cap = 2048;
        int mask = cap - 1;

        byte[] used = new byte[cap];
        int[] hashes = new int[cap];
        int[] counts = new int[cap];
        int[] firstIdx = new int[cap];

        for (int i = 0; i < n; i++) {
            int h = hashString(arr[i]);
            int slot = findOrInsertSlot(arr, i, h, used, hashes, firstIdx, mask);
            counts[slot]++;
        }

        int remaining = k;
        for (int i = 0; i < n; i++) {
            int h = hashString(arr[i]);
            int slot = locateSlot(arr, i, h, used, hashes, firstIdx, mask);
            if (counts[slot] == 1) {
                remaining--;
                if (remaining == 0) {
                    return arr[i];
                }
            }
        }

        return "";
    }

    private static int hashString(String s) {
        int h = 0;
        int len = s.length();
        for (int j = 0; j < len; j++) {
            h = h * 131 + (s.charAt(j) - 'a' + 1);
        }
        return h;
    }

    private static boolean equalsString(String a, String b) {
        int lenA = a.length();
        if (lenA != b.length()) {
            return false;
        }
        for (int j = 0; j < lenA; j++) {
            if (a.charAt(j) != b.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    private static int findOrInsertSlot(
            String[] arr,
            int curIdx,
            int h,
            byte[] used,
            int[] hashes,
            int[] firstIdx,
            int mask
    ) {
        String cur = arr[curIdx];
        int slot = h & mask;
        while (true) {
            if (used[slot] == 0) {
                used[slot] = 1;
                hashes[slot] = h;
                firstIdx[slot] = curIdx;
                return slot;
            }
            if (hashes[slot] == h && equalsString(arr[firstIdx[slot]], cur)) {
                return slot;
            }
            slot = (slot + 1) & mask;
        }
    }

    private static int locateSlot(
            String[] arr,
            int curIdx,
            int h,
            byte[] used,
            int[] hashes,
            int[] firstIdx,
            int mask
    ) {
        String cur = arr[curIdx];
        int slot = h & mask;
        while (true) {
            if (hashes[slot] == h && equalsString(arr[firstIdx[slot]], cur)) {
                return slot;
            }
            slot = (slot + 1) & mask;
        }
    }
}
