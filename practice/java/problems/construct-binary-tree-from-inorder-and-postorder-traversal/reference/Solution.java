import java.util.HashMap;
import java.util.Map;

class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer, Integer> positions = new HashMap<>();
        for (int index = 0; index < inorder.length; index++) {
            positions.put(inorder[index], index);
        }
        return build(postorder, positions, 0, inorder.length, postorder.length);
    }

    private TreeNode build(int[] postorder, Map<Integer, Integer> positions, int start, int end, int postEnd) {
        if (start >= end) {
            return null;
        }
        int value = postorder[postEnd - 1];
        int middle = positions.getOrDefault(value, 0);
        TreeNode left = build(postorder, positions, start, middle, postEnd - (end - middle));
        TreeNode right = build(postorder, positions, middle + 1, end, postEnd - 1);
        return new TreeNode(value, left, right);
    }
}
