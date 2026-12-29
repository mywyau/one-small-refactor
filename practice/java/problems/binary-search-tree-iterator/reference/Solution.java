import java.util.ArrayDeque;
import java.util.Deque;

class BSTIterator {
    private final Deque<TreeNode> pending = new ArrayDeque<>();

    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }

    public int next() {
        TreeNode node = pending.pop();
        pushLeft(node.right);
        return node.val;
    }

    public boolean hasNext() {
        return !pending.isEmpty();
    }

    private void pushLeft(TreeNode node) {
        while (node != null) {
            pending.push(node);
            node = node.left;
        }
    }
}
