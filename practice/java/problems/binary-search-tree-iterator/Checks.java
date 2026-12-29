class Checks extends ModelChecks {
    public static void main(String[] args) {
        BSTIterator iterator = new BSTIterator(tree(7, tree(3), tree(15, tree(9), tree(20))));
        for (int value : new int[]{3, 7, 9, 15, 20}) {
            expect(true, iterator.hasNext());
            expect(true, iterator.hasNext());
            expect(value, iterator.next());
        }
        expect(false, iterator.hasNext());

        BSTIterator single = new BSTIterator(tree(-2));
        expect(true, single.hasNext());
        expect(-2, single.next());
        expect(false, single.hasNext());
        expect(false, new BSTIterator(null).hasNext());
    }
}
