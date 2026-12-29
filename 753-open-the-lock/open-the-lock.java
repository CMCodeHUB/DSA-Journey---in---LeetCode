class Solution {
    public int openLock(String[] deadends, String target) {
        int targetCode = parseCode(target);
        if (targetCode == 0) {
            return 0;
        }

        byte[] state = new byte[10000];
        int numDeadends = deadends.length;
        for (int i = 0; i < numDeadends; i++) {
            state[parseCode(deadends[i])] = 2;
        }

        if (state[0] == 2) {
            return -1;
        }

        int[] queue = new int[10000];
        int[] dist = new int[10000];
        int head = 0;
        int tail = 0;

        state[0] = 1;
        queue[tail] = 0;
        dist[tail] = 0;
        tail++;

        int[] weights = {1000, 100, 10, 1};

        while (head < tail) {
            int cur = queue[head];
            int d = dist[head];
            head++;
            int nextDist = d + 1;

            int[] digits = {
                (cur / 1000) % 10,
                (cur / 100) % 10,
                (cur / 10) % 10,
                cur % 10
            };

            for (int w = 0; w < 4; w++) {
                int digit = digits[w];
                int weight = weights[w];

                int upDigit = (digit == 9) ? 0 : (digit + 1);
                int upCode = cur + (upDigit - digit) * weight;
                if (upCode == targetCode) {
                    return nextDist;
                }
                if (state[upCode] == 0) {
                    state[upCode] = 1;
                    queue[tail] = upCode;
                    dist[tail] = nextDist;
                    tail++;
                }

                int downDigit = (digit == 0) ? 9 : (digit - 1);
                int downCode = cur + (downDigit - digit) * weight;
                if (downCode == targetCode) {
                    return nextDist;
                }
                if (state[downCode] == 0) {
                    state[downCode] = 1;
                    queue[tail] = downCode;
                    dist[tail] = nextDist;
                    tail++;
                }
            }
        }

        return -1;
    }

    private static int parseCode(String s) {
        return ((s.charAt(0) - '0') * 1000)
             + ((s.charAt(1) - '0') * 100)
             + ((s.charAt(2) - '0') * 10)
             + (s.charAt(3) - '0');
    }
}
