class NextTreeNode {
    int val;
    NextTreeNode left;
    NextTreeNode right;
    NextTreeNode next;

    NextTreeNode(int val) {
        this(val, null, null);
    }

    NextTreeNode(int val, NextTreeNode left, NextTreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
