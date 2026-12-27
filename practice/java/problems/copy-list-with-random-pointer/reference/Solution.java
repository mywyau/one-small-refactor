import java.util.HashMap;
import java.util.Map;

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> copies = new HashMap<>();
        Node current = head;
        while (current != null) {
            copies.put(current, new Node(current.val));
            current = current.next;
        }
        current = head;
        while (current != null) {
            Node copy = copies.getOrDefault(current, null);
            if (copy != null) {
                copy.next = copies.getOrDefault(current.next, null);
                copy.random = copies.getOrDefault(current.random, null);
            }
            current = current.next;
        }
        return copies.getOrDefault(head, null);
    }
}
