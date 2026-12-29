import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<int[]> result = new ArrayList<>();
        if (nums2.length == 0 || k == 0) {
            return result.toArray(int[][]::new);
        }
        int rows = Math.min(k, nums1.length);
        long[][] heap = new long[rows][0];
        int size = 0;
        for (int index = 0; index < rows; index++) {
            long sumValue = (long) nums1[index] + (long) nums2[0];
            heapPush(heap, size, new long[]{sumValue, (long) index, 0});
            size += 1;
        }
        while (size > 0 && result.size() < k) {
            long[] entry = heapPop(heap, size);
            size -= 1;
            int row = (int) entry[1];
            int col = (int) entry[2];
            result.add(new int[]{nums1[row], nums2[col]});
            if (col + 1 < nums2.length) {
                long sumValue = (long) nums1[row] + (long) nums2[col + 1];
                heapPush(heap, size, new long[]{sumValue, (long) row, (long) (col + 1)});
                size += 1;
            }
        }
        return result.toArray(int[][]::new);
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
