class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Pair<String, Integer> platform = new Pair<>("platform", 7);
        Pair<Integer, String> reversed = platform.swap();
        String originalLeft = platform.left();
        Integer originalRight = platform.right();
        Integer reversedLeft = reversed.left();
        String reversedRight = reversed.right();
        expect("platform", originalLeft);
        expect(7, originalRight);
        expect(7, reversedLeft);
        expect("platform", reversedRight);

        Pair<Boolean, String> message = new Pair<>(false, "");
        Pair<String, Boolean> swapped = message.swap();
        expect("", swapped.left());
        expect(false, swapped.right());
        expect(false, swapped.swap().left());
        expect("", swapped.swap().right());
    }
}
