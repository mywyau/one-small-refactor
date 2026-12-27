import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        return collect(root, 0, new ArrayList<>());
    }

    private List<Integer> collect(TreeNode root, int depth, List<Integer> resultInput) {
        List<Integer> result = resultInput;
        if (root == null) {
            return result;
        }
        if (depth == result.size()) {
            result.add(root.val);
        }
        result = collect(root.right, depth + 1, result);
        return collect(root.left, depth + 1, result);
    }
}
