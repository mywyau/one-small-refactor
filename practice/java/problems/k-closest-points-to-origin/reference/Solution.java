class Solution {
    public int[][] kClosest(int[][] points, int k) {
        if (k == 0) {
            return new int[][]{};
        }
        long[][] heap = new long[k][0];
        int size = 0;
        for (int index = 0; index < points.length; index++) {
            long x = (long) points[index][0];
            long y = (long) points[index][1];
            long distance = x * x + y * y;
            if (size < k) {
                heapPush(heap, size, new long[]{-distance, (long) index});
                size += 1;
            } else if (-distance > heap[0][0]) {
                heapPop(heap, size);
                heapPush(heap, size - 1, new long[]{-distance, (long) index});
            }
        }
        int[][] nearest = new int[k][0];
        for (int index = 0; index < k; index++) {
            nearest[index] = points[(int) heap[index][1]];
        }
        return nearest;
    }

    private void heapPush(long[][] heap, int size, long[] entry) {
        int index = size;
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent][0] <= entry[0]) {
                heap[index] = entry;
                return;
            }
            heap[index] = heap[parent];
            index = parent;
        }
        heap[0] = entry;
    }

    private long[] heapPop(long[][] heap, int size) {
        long[] smallest = heap[0];
        long[] last = heap[size - 1];
        int remaining = size - 1;
        int index = 0;
        int child = 1;
        while (child < remaining) {
            if (child + 1 < remaining && heap[child + 1][0] < heap[child][0]) {
                child += 1;
            }
            if (last[0] <= heap[child][0]) {
                heap[index] = last;
                return smallest;
            }
            heap[index] = heap[child];
            index = child;
            child = 2 * index + 1;
        }
        heap[index] = last;
        return smallest;
    }
}
