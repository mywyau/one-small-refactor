class Solution {
    public NextTreeNode connect(NextTreeNode root) {
        NextTreeNode level = root;
        if (level != null) {
            level.next = null;
        }
        while (level != null) {
            NextTreeNode dummy = new NextTreeNode(0);
            NextTreeNode tail = dummy;
            NextTreeNode current = level;
            while (current != null) {
                if (current.left != null) {
                    tail.next = current.left;
                    tail = current.left;
                }
                if (current.right != null) {
                    tail.next = current.right;
                    tail = current.right;
                }
                current = current.next;
            }
            tail.next = null;
            level = dummy.next;
        }
        return root;
    }
}
