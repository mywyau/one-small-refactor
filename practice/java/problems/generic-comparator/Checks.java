import java.util.Comparator;

class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Comparator<String> byLength = Comparator.comparingInt(String::length);
        String longer = solution.higher("owl", "lemur", byLength);
        expect("lemur", longer);
        expect("dog", solution.higher("dog", "cat", byLength));
        expect("elephant", solution.higher("elephant", "fox", byLength));

        Integer larger = solution.higher(8, 3, Integer::compare);
        Integer smaller = solution.higher(8, 3, (a, b) -> Integer.compare(b, a));
        expect(8, larger);
        expect(3, smaller);
    }
}
