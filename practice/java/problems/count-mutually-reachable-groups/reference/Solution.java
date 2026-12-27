class Solution {
    public int countMutualGroups(int locations, int[][] roads) {
        int[][] outgoing = edges(locations, roads, 0, 1);
        int[][] incoming = edges(locations, roads, 1, 0);
        boolean[] done = new boolean[locations];
        int[] order = new int[locations];
        int[] count = new int[1];
        for (int location = 0; location < locations; location++) {
            finish(location, outgoing, done, order, count);
        }
        boolean[] visited = new boolean[locations];
        int groups = 0;
        for (int index = locations - 1; index > -1; index--) {
            int entry = order[index];
            if (!visited[entry]) {
                groups += 1;
                visit(entry, incoming, visited);
            }
        }
        return groups;
    }

    private int[][] edges(int locations, int[][] roads, int origin, int destination) {
        int[] counts = new int[locations];
        for (int[] road : roads) {
            counts[road[origin]] += 1;
        }
        int[][] adjacent = new int[locations][0];
        for (int location = 0; location < locations; location++) {
            adjacent[location] = new int[counts[location]];
            counts[location] = 0;
        }
        for (int[] road : roads) {
            int location = road[origin];
            adjacent[location][counts[location]] = road[destination];
            counts[location] += 1;
        }
        return adjacent;
    }

    private void finish(int location, int[][] adjacent, boolean[] seen, int[] order, int[] count) {
        if (seen[location]) {
            return;
        }
        seen[location] = true;
        for (int neighbour : adjacent[location]) {
            finish(neighbour, adjacent, seen, order, count);
        }
        order[count[0]] = location;
        count[0] += 1;
    }

    private void visit(int location, int[][] adjacent, boolean[] seen) {
        if (seen[location]) {
            return;
        }
        seen[location] = true;
        for (int neighbour : adjacent[location]) {
            visit(neighbour, adjacent, seen);
        }
    }
}
