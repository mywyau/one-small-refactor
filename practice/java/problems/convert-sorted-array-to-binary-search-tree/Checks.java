import java.util.ArrayList;
import java.util.List;

class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = new int[]{-7, -1, 2, 5, 9, 11, 20};
        checkBalanced(input1, solution.sortedArrayToBST(input1));
        var input2 = new int[]{1, 3};
        checkBalanced(input2, solution.sortedArrayToBST(input2));
        var input3 = new int[]{5};
        checkBalanced(input3, solution.sortedArrayToBST(input3));
        var input4 = new int[]{};
        checkBalanced(input4, solution.sortedArrayToBST(input4));
    }

    private static void checkBalanced(int[] expected, TreeNode root) {
        List<Integer> values = new ArrayList<>();
        height(root, values);
        expect(expected, values.stream().mapToInt(Integer::intValue).toArray());
    }

    private static int height(TreeNode node, List<Integer> values) {
        if (node == null) return 0;
        int left = height(node.left, values);
        values.add(node.val);
        int right = height(node.right, values);
        expect(true, Math.abs(left - right) <= 1);
        return 1 + Math.max(left, right);
    }
}
