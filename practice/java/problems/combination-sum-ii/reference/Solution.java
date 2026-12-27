import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int[] sortedValues = candidates.clone();
        Arrays.sort(sortedValues);
        return search(sortedValues, 0, target, new ArrayList<>(), new ArrayList<>());
    }

    private List<List<Integer>> search(int[] values, int first, int remaining, List<Integer> pathInput, List<List<Integer>> resultInput) {
        List<Integer> path = pathInput;
        List<List<Integer>> result = resultInput;
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return result;
        }
        int index = first;
        while (index < values.length && values[index] <= remaining) {
            if (index == first || values[index] != values[index - 1]) {
                path.add(values[index]);
                result = search(values, index + 1, remaining - values[index], path, result);
                path.remove(path.size() - 1);
            }
            index += 1;
        }
        return result;
    }
}
