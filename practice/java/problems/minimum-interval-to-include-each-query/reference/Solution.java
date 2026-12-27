import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[][] ordered = intervals.clone();
        Arrays.sort(ordered, Comparator.comparingInt(row -> row[0]));
        int[][] indexed = new int[queries.length][2];
        for (int index = 0; index < queries.length; index++) {
            indexed[index][0] = queries[index];
            indexed[index][1] = index;
        }
        Arrays.sort(indexed, Comparator.comparingInt(row -> row[0]));
        int[] answers = new int[queries.length];
        int[][] heap = new int[ordered.length][0];
        int size = 0;
        int current = 0;
        for (int[] query : indexed) {
            int value = query[0];
            while (current < ordered.length && ordered[current][0] <= value) {
                int end = ordered[current][1];
                int length = end - ordered[current][0] + 1;
                heapPush(heap, size, new int[]{length, end});
                size += 1;
                current += 1;
            }
            while (size > 0 && heap[0][1] < value) {
                heapPop(heap, size);
                size -= 1;
            }
            if (size == 0) {
                answers[query[1]] = -1;
            } else {
                answers[query[1]] = heap[0][0];
            }
        }
        return answers;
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
