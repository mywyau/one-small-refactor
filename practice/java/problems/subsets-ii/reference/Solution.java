import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int[] sortedValues = nums.clone();
        Arrays.sort(sortedValues);
        return search(sortedValues, 0, new ArrayList<>(), new ArrayList<>());
    }

    private List<List<Integer>> search(int[] nums, int first, List<Integer> pathInput, List<List<Integer>> resultInput) {
        List<Integer> path = pathInput;
        List<List<Integer>> result = resultInput;
        result.add(new ArrayList<>(path));
        for (int index = first; index < nums.length; index++) {
            if (index == first || nums[index] != nums[index - 1]) {
                path.add(nums[index]);
                result = search(nums, index + 1, path, result);
                path.remove(path.size() - 1);
            }
        }
        return result;
    }
}
