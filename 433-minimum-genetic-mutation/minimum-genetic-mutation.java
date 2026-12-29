class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        int startCode = encode(startGene);
        int endCode = encode(endGene);

        int n = bank.length;
        int[] bankCodes = new int[n];
        boolean endInBank = false;
        for (int i = 0; i < n; i++) {
            int code = encode(bank[i]);
            bankCodes[i] = code;
            if (code == endCode) {
                endInBank = true;
            }
        }

        if (!endInBank) {
            return -1;
        }
        if (startCode == endCode) {
            return 0;
        }

        byte[] visited = new byte[65536];
        int[] queue = new int[16];
        int[] steps = new int[16];
        int head = 0;
        int tail = 0;

        visited[startCode] = 1;
        queue[tail] = startCode;
        steps[tail] = 0;
        tail++;

        while (head < tail) {
            int cur = queue[head];
            int d = steps[head];
            head++;

            for (int pos = 0; pos < 8; pos++) {
                int shift = pos << 1;
                int curBase = (cur >>> shift) & 3;
                int cleared = cur & ~(3 << shift);

                for (int nb = 0; nb < 4; nb++) {
                    if (nb == curBase) {
                        continue;
                    }
                    int next = cleared | (nb << shift);
                    if (visited[next] != 0) {
                        continue;
                    }

                    boolean valid = false;
                    for (int i = 0; i < n; i++) {
                        if (bankCodes[i] == next) {
                            valid = true;
                            break;
                        }
                    }

                    if (valid) {
                        if (next == endCode) {
                            return d + 1;
                        }
                        visited[next] = 1;
                        queue[tail] = next;
                        steps[tail] = d + 1;
                        tail++;
                    }
                }
            }
        }

        return -1;
    }

    private static int encode(String gene) {
        int code = 0;
        for (int i = 0; i < 8; i++) {
            char ch = gene.charAt(i);
            int val = 0;
            if (ch == 'C') {
                val = 1;
            } else if (ch == 'G') {
                val = 2;
            } else if (ch == 'T') {
                val = 3;
            }
            code = (code << 2) | val;
        }
        return code;
    }
}
