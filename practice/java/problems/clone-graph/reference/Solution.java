import java.util.HashMap;
import java.util.Map;

class Solution {
    public Node cloneGraph(Node node) {
        return copy(node, new HashMap<>());
    }

    private Node copy(Node node, Map<Node, Node> copied) {
        if (node == null) {
            return null;
        }
        Node existing = copied.getOrDefault(node, null);
        if (existing != null) {
            return existing;
        }
        Node cloned = new Node(node.val);
        copied.put(node, cloned);
        for (Node neighbour : node.neighbors) {
            Node nextNode = copy(neighbour, copied);
            if (nextNode != null) {
                cloned.neighbors.add(nextNode);
            }
        }
        return cloned;
    }
}
