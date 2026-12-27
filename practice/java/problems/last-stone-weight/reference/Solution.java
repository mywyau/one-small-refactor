class Solution {
    public int lastStoneWeight(int[] stones) {
        int[][] heap = new int[stones.length][0];
        int size = 0;
        for (int stone : stones) {
            heapPush(heap, size, new int[]{-stone});
            size += 1;
        }
        while (size > 1) {
            int largest = -heapPop(heap, size)[0];
            size -= 1;
            int next = -heapPop(heap, size)[0];
            size -= 1;
            if (largest > next) {
                heapPush(heap, size, new int[]{next - largest});
                size += 1;
            }
        }
        if (size == 0) {
            return 0;
        }
        return -heap[0][0];
    }

    private void heapPush(int[][] heap, int size, int[] entry) {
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

    private int[] heapPop(int[][] heap, int size) {
        int[] smallest = heap[0];
        int[] last = heap[size - 1];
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
