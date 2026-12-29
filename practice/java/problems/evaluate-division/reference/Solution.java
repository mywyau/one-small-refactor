import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Integer> indices = new HashMap<>();
        int capacity = 2 * equations.size() + 1;
        double[][] edges = new double[capacity][capacity];
        int nextIndex = 1;
        for (int index = 0; index < equations.size(); index++) {
            String first = equations.get(index).get(0);
            String second = equations.get(index).get(1);
            if (indices.getOrDefault(first, 0) == 0) {
                indices.put(first, nextIndex);
                nextIndex += 1;
            }
            if (indices.getOrDefault(second, 0) == 0) {
                indices.put(second, nextIndex);
                nextIndex += 1;
            }
            int a = indices.getOrDefault(first, 0);
            int b = indices.getOrDefault(second, 0);
            edges[a][b] = values[index];
            edges[b][a] = 1.0 / values[index];
        }
        double[] result = new double[queries.size()];
        for (int index = 0; index < queries.size(); index++) {
            int origin = indices.getOrDefault(queries.get(index).get(0), 0);
            int target = indices.getOrDefault(queries.get(index).get(1), 0);
            result[index] = -1.0;
            if (origin > 0 && target > 0) {
                boolean[] visited = new boolean[nextIndex];
                result[index] = ratio(edges, visited, origin, target);
            }
        }
        return result;
    }

    private double ratio(double[][] edges, boolean[] visited, int current, int target) {
        if (current == target) {
            return 1.0;
        }
        visited[current] = true;
        for (int neighbour = 1; neighbour < visited.length; neighbour++) {
            if (!visited[neighbour] && edges[current][neighbour] > 0.0) {
                double remainder = ratio(edges, visited, neighbour, target);
                if (remainder > 0.0) {
                    return edges[current][neighbour] * remainder;
                }
            }
        }
        return -1.0;
    }
}
