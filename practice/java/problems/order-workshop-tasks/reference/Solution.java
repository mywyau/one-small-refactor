class Solution {
    public int[] scheduleTasks(int tasks, int[][] prerequisites) {
        int[] incoming = new int[tasks];
        int[] outgoing = new int[tasks];
        for (int[] pair : prerequisites) {
            incoming[pair[0]] += 1;
            outgoing[pair[1]] += 1;
        }
        int[][] dependents = new int[tasks][0];
        for (int task = 0; task < tasks; task++) {
            dependents[task] = new int[outgoing[task]];
            outgoing[task] = 0;
        }
        for (int[] pair : prerequisites) {
            int prerequisite = pair[1];
            dependents[prerequisite][outgoing[prerequisite]] = pair[0];
            outgoing[prerequisite] += 1;
        }
        int[][] ready = new int[tasks][0];
        int size = 0;
        for (int task = 0; task < tasks; task++) {
            if (incoming[task] == 0) {
                heapPush(ready, size, new int[]{task});
                size += 1;
            }
        }
        int[] order = new int[tasks];
        int count = 0;
        while (size > 0) {
            int task = heapPop(ready, size)[0];
            size -= 1;
            order[count] = task;
            count += 1;
            for (int dependent : dependents[task]) {
                incoming[dependent] -= 1;
                if (incoming[dependent] == 0) {
                    heapPush(ready, size, new int[]{dependent});
                    size += 1;
                }
            }
        }
        if (count != tasks) {
            return new int[]{};
        }
        return order;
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
