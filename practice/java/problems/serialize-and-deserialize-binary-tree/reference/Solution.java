import java.util.Arrays;
import java.util.Iterator;

class Codec {
    public String serialize(TreeNode root) {
        StringBuilder encoded = new StringBuilder();
        write(root, encoded);
        return encoded.toString();
    }

    public TreeNode deserialize(String data) {
        return read(Arrays.asList(data.split(",")).iterator());
    }

    private void write(TreeNode node, StringBuilder encoded) {
        if (!encoded.isEmpty()) {
            encoded.append(',');
        }
        if (node == null) {
            encoded.append('#');
            return;
        }
        encoded.append(node.val);
        write(node.left, encoded);
        write(node.right, encoded);
    }

    private TreeNode read(Iterator<String> tokens) {
        String token = tokens.next();
        if (token.equals("#")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = read(tokens);
        node.right = read(tokens);
        return node;
    }
}
