class QuadNode {
    boolean val;
    boolean isLeaf;
    QuadNode topLeft;
    QuadNode topRight;
    QuadNode bottomLeft;
    QuadNode bottomRight;

    QuadNode(boolean val, boolean isLeaf) {
        this(val, isLeaf, null, null, null, null);
    }

    QuadNode(boolean val, boolean isLeaf, QuadNode topLeft, QuadNode topRight, QuadNode bottomLeft, QuadNode bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
