import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combine(int n, int k) {
        return collect(n, k, 1, new ArrayList<>(), new ArrayList<>());
    }

    private List<List<Integer>> collect(int n, int remaining, int start, List<Integer> path, List<List<Integer>> result) {
        List<List<Integer>> output = result;
        List<Integer> current = path;
        if (remaining == 0) {
            output.add(new ArrayList<>(current));
            return output;
        }
        for (int value = start; value < n - remaining + 2; value++) {
            current.add(value);
            output = collect(n, remaining - 1, value + 1, current, output);
            current.remove(current.size() - 1);
        }
        return output;
    }
}
