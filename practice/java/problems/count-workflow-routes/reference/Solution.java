class Solution {
    public int countRoutes(int tasks, int[][] links, int start, int finish) {
        int[] incoming = new int[tasks];
        int[] degree = new int[tasks];
        for (int[] link : links) {
            degree[link[0]] += 1;
            incoming[link[1]] += 1;
        }
        int[][] nextTasks = new int[tasks][0];
        for (int task = 0; task < tasks; task++) {
            nextTasks[task] = new int[degree[task]];
            degree[task] = 0;
        }
        for (int[] link : links) {
            int origin = link[0];
            nextTasks[origin][degree[origin]] = link[1];
            degree[origin] += 1;
        }
        int[] paths = new int[tasks];
        paths[start] = 1;
        int[] queue = new int[tasks];
        int next = 0;
        for (int task = 0; task < tasks; task++) {
            if (incoming[task] == 0) {
                queue[next] = task;
                next += 1;
            }
        }
        int read = 0;
        while (read < next) {
            int task = queue[read];
            read += 1;
            for (int neighbor : nextTasks[task]) {
                paths[neighbor] = (paths[neighbor] + paths[task]) % 1000000007;
                incoming[neighbor] -= 1;
                if (incoming[neighbor] == 0) {
                    queue[next] = neighbor;
                    next += 1;
                }
            }
        }
        return paths[finish];
    }
}
