class Solution {
    public String tictactoe(int[][] moves) {
        int[] lines = new int[8];
        int m = moves.length;

        for (int i = 0; i < m; i++) {
            int r = moves[i][0];
            int c = moves[i][1];
            int delta = ((i & 1) == 0) ? 1 : -1;

            int rowScore = lines[r] += delta;
            if (rowScore == 3) {
                return "A";
            }
            if (rowScore == -3) {
                return "B";
            }

            int colScore = lines[3 + c] += delta;
            if (colScore == 3) {
                return "A";
            }
            if (colScore == -3) {
                return "B";
            }

            if (r == c) {
                int diagScore = lines[6] += delta;
                if (diagScore == 3) {
                    return "A";
                }
                if (diagScore == -3) {
                    return "B";
                }
            }

            if (r + c == 2) {
                int antiScore = lines[7] += delta;
                if (antiScore == 3) {
                    return "A";
                }
                if (antiScore == -3) {
                    return "B";
                }
            }
        }

        return (m == 9) ? "Draw" : "Pending";
    }
}