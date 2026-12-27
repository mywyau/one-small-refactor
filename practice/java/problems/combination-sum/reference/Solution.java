import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return search(candidates, 0, target, new ArrayList<>(), new ArrayList<>());
    }

    private List<List<Integer>> search(int[] candidates, int first, int remaining, List<Integer> pathInput, List<List<Integer>> resultInput) {
        List<Integer> path = pathInput;
        List<List<Integer>> result = resultInput;
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return result;
        }
        for (int index = first; index < candidates.length; index++) {
            int value = candidates[index];
            if (value <= remaining) {
                path.add(value);
                result = search(candidates, index, remaining - value, path, result);
                path.remove(path.size() - 1);
            }
        }
        return result;
    }
}
