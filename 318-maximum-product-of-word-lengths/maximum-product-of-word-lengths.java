class Solution {
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] masks = new int[n];
        int[] lengths = new int[n];

        for (int i = 0; i < n; i++) {
            String w = words[i];
            int len = w.length();
            int mask = 0;
            for (int j = 0; j < len; j++) {
                mask |= 1 << (w.charAt(j) - 'a');
            }
            masks[i] = mask;
            lengths[i] = len;
        }

        int maxProd = 0;
        for (int i = 0; i < n; i++) {
            int lenI = lengths[i];
            int maskI = masks[i];
            for (int j = i + 1; j < n; j++) {
                int lenJ = lengths[j];
                int prod = lenI * lenJ;
                if (prod > maxProd && (maskI & masks[j]) == 0) {
                    maxProd = prod;
                }
            }
        }

        return maxProd;
    }
}
