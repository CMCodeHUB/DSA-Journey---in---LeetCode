class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] delta = new int[n + 1];

        for (int i = 0, m = trust.length; i < m; i++) {
            int[] edge = trust[i];
            delta[edge[0]]--;
            delta[edge[1]]++;
        }

        int target = n - 1;
        for (int person = 1; person <= n; person++) {
            if (delta[person] == target) {
                return person;
            }
        }

        return -1;
    }
}