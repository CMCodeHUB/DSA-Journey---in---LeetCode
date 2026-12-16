class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int capacity = m * n;
        int[] stack = new int[capacity];
        int islands = 0;

        for (int r = 0; r < m; r++) {
            char[] row = grid[r];
            for (int c = 0; c < n; c++) {
                if (row[c] != '1') {
                    continue;
                }

                islands++;
                row[c] = '0';
                int top = 0;
                stack[top++] = r * n + c;

                while (top > 0) {
                    int cell = stack[--top];
                    int cr = cell / n;
                    int cc = cell - cr * n;

                    if (cr > 0 && grid[cr - 1][cc] == '1') {
                        grid[cr - 1][cc] = '0';
                        stack[top++] = (cr - 1) * n + cc;
                    }
                    if (cr + 1 < m && grid[cr + 1][cc] == '1') {
                        grid[cr + 1][cc] = '0';
                        stack[top++] = (cr + 1) * n + cc;
                    }
                    if (cc > 0 && grid[cr][cc - 1] == '1') {
                        grid[cr][cc - 1] = '0';
                        stack[top++] = cr * n + (cc - 1);
                    }
                    if (cc + 1 < n && grid[cr][cc + 1] == '1') {
                        grid[cr][cc + 1] = '0';
                        stack[top++] = cr * n + (cc + 1);
                    }
                }
            }
        }

        return islands;
    }
}
