import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int minimumCableCost(int stationCount, int[][] cables) {
        if (stationCount <= 1) {
            return 0;
        }
        int[][] ordered = cables.clone();
        Arrays.sort(ordered, Comparator.comparingInt(row -> row[2]));
        int[] parents = new int[stationCount];
        int[] sizes = new int[stationCount];
        for (int station = 0; station < stationCount; station++) {
            parents[station] = station;
            sizes[station] = 1;
        }
        int connected = 0;
        int total = 0;
        for (int[] cable : ordered) {
            int left = find(parents, cable[0]);
            int right = find(parents, cable[1]);
            if (left != right) {
                total += cable[2];
                connected += 1;
                if (connected == stationCount - 1) {
                    return total;
                }
                if (sizes[left] < sizes[right]) {
                    parents[left] = right;
                    sizes[right] += sizes[left];
                } else {
                    parents[right] = left;
                    sizes[left] += sizes[right];
                }
            }
        }
        return -1;
    }

    private int find(int[] parents, int station) {
        int root = station;
        while (parents[root] != root) {
            parents[root] = parents[parents[root]];
            root = parents[root];
        }
        return root;
    }
}
