class Solution {
    public boolean judgeCircle(String moves) {
        int x = 0;
        int y = 0;
        int n = moves.length();

        for (int i = 0; i < n; i++) {
            char dir = moves.charAt(i);
            if (dir == 'R') {
                x++;
            } else if (dir == 'L') {
                x--;
            } else if (dir == 'U') {
                y++;
            } else if (dir == 'D') {
                y--;
            }
        }

        return x == 0 && y == 0;
    }
}
