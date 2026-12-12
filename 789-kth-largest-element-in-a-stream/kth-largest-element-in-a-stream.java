class KthLargest {
    private final int[] heap;
    private final int k;
    private int size;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.heap = new int[k];
        this.size = 0;

        int initial = nums.length < k ? nums.length : k;
        for (int i = 0; i < initial; i++) {
            heap[i] = nums[i];
        }
        this.size = initial;

        for (int i = (size >>> 1) - 1; i >= 0; i--) {
            siftDown(i);
        }

        for (int i = initial; i < nums.length; i++) {
            if (nums[i] > heap[0]) {
                heap[0] = nums[i];
                siftDown(0);
            }
        }
    }

    public int add(int val) {
        if (size < k) {
            heap[size] = val;
            siftUp(size++);
        } else if (val > heap[0]) {
            heap[0] = val;
            siftDown(0);
        }
        return heap[0];
    }

    private void siftUp(int idx) {
        int val = heap[idx];
        while (idx > 0) {
            int parent = (idx - 1) >>> 1;
            int pVal = heap[parent];
            if (val >= pVal) {
                break;
            }
            heap[idx] = pVal;
            idx = parent;
        }
        heap[idx] = val;
    }

    private void siftDown(int idx) {
        int val = heap[idx];
        int half = size >>> 1;
        while (idx < half) {
            int child = (idx << 1) + 1;
            int cVal = heap[child];
            int right = child + 1;
            if (right < size && heap[right] < cVal) {
                child = right;
                cVal = heap[right];
            }
            if (val <= cVal) {
                break;
            }
            heap[idx] = cVal;
            idx = child;
        }
        heap[idx] = val;
    }
}
