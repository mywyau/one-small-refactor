import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        List<TreeNode> queue = new ArrayList<>();
        if (root != null) {
            queue.add(root);
        }
        int read = 0;
        boolean forward = true;
        while (read < queue.size()) {
            int end = queue.size();
            int width = end - read;
            int[] values = new int[width];
            for (int index = 0; index < width; index++) {
                TreeNode current = queue.get(read);
                read += 1;
                if (current != null) {
                    if (forward) {
                        values[index] = current.val;
                    } else {
                        values[width - 1 - index] = current.val;
                    }
                    if (current.left != null) {
                        queue.add(current.left);
                    }
                    if (current.right != null) {
                        queue.add(current.right);
                    }
                }
            }
            List<Integer> level = new ArrayList<>();
            for (int value : values) {
                level.add(value);
            }
            result.add(level);
            forward = !forward;
        }
        return result;
    }
}
