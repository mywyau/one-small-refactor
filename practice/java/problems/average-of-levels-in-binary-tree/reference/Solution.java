import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> result = new ArrayList<>();
        List<TreeNode> queue = new ArrayList<>();
        if (root != null) {
            queue.add(root);
        }
        int read = 0;
        while (read < queue.size()) {
            int end = queue.size();
            int width = end - read;
            double sumValue = 0.0;
            while (read < end) {
                TreeNode nodeValue = queue.get(read);
                read += 1;
                if (nodeValue != null) {
                    sumValue += (double) nodeValue.val;
                    if (nodeValue.left != null) {
                        queue.add(nodeValue.left);
                    }
                    if (nodeValue.right != null) {
                        queue.add(nodeValue.right);
                    }
                }
            }
            result.add(sumValue / (double) width);
        }
        return result;
    }
}
