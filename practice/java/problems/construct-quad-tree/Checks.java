class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        quadEq(new QuadNode(false, true), solution.construct(new int[][]{new int[]{0}}));
        quadEq(new QuadNode(true, true), solution.construct(new int[][]{new int[]{1, 1}, new int[]{1, 1}}));
        quadEq(new QuadNode(false, false, new QuadNode(false, true), new QuadNode(true, true), new QuadNode(true, true), new QuadNode(false, true)), solution.construct(new int[][]{new int[]{0, 1}, new int[]{1, 0}}));
        quadEq(new QuadNode(false, false, new QuadNode(true, true), new QuadNode(false, true), new QuadNode(true, true), new QuadNode(true, true)), solution.construct(new int[][]{new int[]{1, 1, 0, 0}, new int[]{1, 1, 0, 0}, new int[]{1, 1, 1, 1}, new int[]{1, 1, 1, 1}}));
    }

    private static void quadEq(QuadNode expected, QuadNode actual) {
        if (expected == null || actual == null) {
            expect(expected, actual);
            return;
        }
        expect(expected.isLeaf, actual.isLeaf);
        if (expected.isLeaf) expect(expected.val, actual.val);
        quadEq(expected.topLeft, actual.topLeft);
        quadEq(expected.topRight, actual.topRight);
        quadEq(expected.bottomLeft, actual.bottomLeft);
        quadEq(expected.bottomRight, actual.bottomRight);
    }
}
