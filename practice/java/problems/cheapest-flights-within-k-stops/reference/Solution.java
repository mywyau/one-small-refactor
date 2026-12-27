class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] costs = new int[n];
        for (int airport = 0; airport < n; airport++) {
            costs[airport] = -1;
        }
        costs[src] = 0;
        for (int step = 0; step < k + 1; step++) {
            int[] next = costs.clone();
            for (int[] flight : flights) {
                int origin = flight[0];
                int destination = flight[1];
                if (costs[origin] >= 0) {
                    int candidate = costs[origin] + flight[2];
                    if (next[destination] == -1 || candidate < next[destination]) {
                        next[destination] = candidate;
                    }
                }
            }
            costs = next;
        }
        return costs[dst];
    }
}
