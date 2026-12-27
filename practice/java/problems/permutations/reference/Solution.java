import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length];
        return search(nums, used, new ArrayList<>(), new ArrayList<>());
    }

    private List<List<Integer>> search(int[] nums, boolean[] used, List<Integer> pathInput, List<List<Integer>> resultInput) {
        List<Integer> path = pathInput;
        List<List<Integer>> result = resultInput;
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return result;
        }
        for (int index = 0; index < nums.length; index++) {
            if (!used[index]) {
                used[index] = true;
                path.add(nums[index]);
                result = search(nums, used, path, result);
                path.remove(path.size() - 1);
                used[index] = false;
            }
        }
        return result;
    }
}
