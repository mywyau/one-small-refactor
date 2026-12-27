class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        long[] distances = shortestPaths(n + 1, times, k);
        long delay = 0;
        for (int nodeIndex = 1; nodeIndex < n + 1; nodeIndex++) {
            if (distances[nodeIndex] < 0) {
                return -1;
            }
            delay = Math.max(delay, distances[nodeIndex]);
        }
        return (int) delay;
    }

    private long[] shortestPaths(int locations, int[][] roads, int start) {
        long[] distances = new long[locations];
        int[] firstEdge = new int[locations];
        int[] nextEdge = new int[roads.length];
        for (int location = 0; location < locations; location++) {
            distances[location] = -1;
            firstEdge[location] = -1;
        }
        for (int edge = 0; edge < roads.length; edge++) {
            int origin = roads[edge][0];
            nextEdge[edge] = firstEdge[origin];
            firstEdge[origin] = edge;
        }
        distances[start] = 0;
        long[][] frontier = new long[roads.length + 1][0];
        heapPush(frontier, 0, new long[]{0, (long) start});
        int size = 1;
        while (size > 0) {
            long[] entry = heapPop(frontier, size);
            size -= 1;
            long distance = entry[0];
            int location = (int) entry[1];
            if (distance == distances[location]) {
                int edge = firstEdge[location];
                while (edge != -1) {
                    int destination = roads[edge][1];
                    long candidate = distance + (long) roads[edge][2];
                    if (distances[destination] < 0 || candidate < distances[destination]) {
                        distances[destination] = candidate;
                        heapPush(frontier, size, new long[]{candidate, (long) destination});
                        size += 1;
                    }
                    edge = nextEdge[edge];
                }
            }
        }
        return distances;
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
