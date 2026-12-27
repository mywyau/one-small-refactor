import java.util.HashMap;
import java.util.Map;

class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> positions = new HashMap<>();
        for (int index = 0; index < inorder.length; index++) {
            positions.put(inorder[index], index);
        }
        return build(preorder, positions, 0, 0, inorder.length);
    }

    private TreeNode build(int[] preorder, Map<Integer, Integer> positions, int start, int left, int right) {
        if (left >= right) {
            return null;
        }
        int value = preorder[start];
        int index = positions.getOrDefault(value, 0);
        TreeNode root = new TreeNode(value);
        root.left = build(preorder, positions, start + 1, left, index);
        root.right = build(preorder, positions, start + 1 + index - left, index + 1, right);
        return root;
    }
}
