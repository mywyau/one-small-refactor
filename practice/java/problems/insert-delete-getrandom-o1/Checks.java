class Checks extends PracticeChecks {
    public static void main(String[] args) {
        RandomizedSet set = new RandomizedSet();
        expect(false, set.remove(7));
        expect(true, set.insert(7));
        expect(false, set.insert(7));
        expect(7, set.getRandom());
        expect(true, set.insert(-4));
        expect(true, set.insert(9));
        int draw = set.getRandom();
        expect(true, draw == 7 || draw == -4 || draw == 9);
        expect(true, set.remove(7));
        expect(true, set.remove(9));
        expect(false, set.remove(9));
        expect(-4, set.getRandom());
        expect(true, set.remove(-4));
        expect(true, set.insert(9));
        expect(9, set.getRandom());
    }
}
