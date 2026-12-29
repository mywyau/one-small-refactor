import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int[][] projects = new int[profits.length][2];
        for (int index = 0; index < profits.length; index++) {
            projects[index][0] = capital[index];
            projects[index][1] = profits[index];
        }
        Arrays.sort(projects, Comparator.comparingInt(row -> row[0]));
        int[][] available = new int[profits.length][0];
        int size = 0;
        int next = 0;
        int balance = w;
        for (int step = 0; step < k; step++) {
            while (next < projects.length && projects[next][0] <= balance) {
                heapPush(available, size, new int[]{-projects[next][1]});
                size += 1;
                next += 1;
            }
            if (size == 0) {
                return balance;
            }
            int[] choice = heapPop(available, size);
            balance -= choice[0];
            size -= 1;
        }
        return balance;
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
