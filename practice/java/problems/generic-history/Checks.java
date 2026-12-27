class Checks extends PracticeChecks {
    public static void main(String[] args) {
        History<String> events = new History<>();
        History<Integer> scores = new History<>();
        expect(0, events.size());
        expect(0, scores.size());

        events.add("opened");
        scores.add(7);
        events.add("saved");
        events.add("saved");
        scores.add(-2);

        String firstEvent = events.get(0);
        Integer lastScore = scores.get(1);
        expect("opened", firstEvent);
        expect("saved", events.get(1));
        expect("saved", events.get(2));
        expect(7, scores.get(0));
        expect(-2, lastScore);
        expect(3, events.size());
        expect(2, scores.size());
    }
}
