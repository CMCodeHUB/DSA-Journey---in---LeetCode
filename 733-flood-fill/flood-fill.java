class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int startColor = image[sr][sc];
        if (startColor == color) {
            return image;
        }

        int rows = image.length;
        int cols = image[0].length;
        int[] queue = new int[rows * cols];
        int head = 0;
        int tail = 0;

        image[sr][sc] = color;
        queue[tail++] = (sr << 8) | sc;

        while (head < tail) {
            int packed = queue[head++];
            int r = packed >>> 8;
            int c = packed & 0xFF;

            if (r > 0 && image[r - 1][c] == startColor) {
                image[r - 1][c] = color;
                queue[tail++] = ((r - 1) << 8) | c;
            }
            if (r + 1 < rows && image[r + 1][c] == startColor) {
                image[r + 1][c] = color;
                queue[tail++] = ((r + 1) << 8) | c;
            }
            if (c > 0 && image[r][c - 1] == startColor) {
                image[r][c - 1] = color;
                queue[tail++] = (r << 8) | (c - 1);
            }
            if (c + 1 < cols && image[r][c + 1] == startColor) {
                image[r][c + 1] = color;
                queue[tail++] = (r << 8) | (c + 1);
            }
        }

        return image;
    }
}