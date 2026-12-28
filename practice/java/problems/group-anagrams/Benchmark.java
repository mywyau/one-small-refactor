import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Benchmark {
    private static long measure(int size) {
        String[] words = new String[size];
        Map<String, String> partners = new HashMap<>();
        for (int group = 0; group < size / 2; group++) {
            StringBuilder word = new StringBuilder();
            int code = group;
            // Each place uses a disjoint alphabet so two groups cannot be anagrams.
            for (int place = 0; place < 5; place++) {
                word.append((char) ('a' + 5 * place + code % 5));
                code /= 5;
            }
            String first = word.toString();
            String second = word.reverse().toString();
            words[group] = first;
            words[size - 1 - group] = second;
            partners.put(first, second);
            partners.put(second, first);
        }
        Solution solution = new Solution();

        long start = System.nanoTime();
        List<List<String>> answer = solution.groupAnagrams(words);
        long elapsed = System.nanoTime() - start;

        if (answer == null || answer.size() != size / 2) {
            throw new AssertionError("Incorrect result at input size " + size);
        }
        for (List<String> group : answer) {
            if (group == null || group.size() != 2) {
                throw new AssertionError("Incorrect group at input size " + size);
            }
            String partner = partners.remove(group.get(0));
            if (partner == null || !partner.equals(group.get(1))) {
                throw new AssertionError("Incorrect group at input size " + size);
            }
            partners.remove(partner);
        }
        return elapsed;
    }

    public static void main(String[] args) throws Exception {
        BenchmarkSupport.run(Benchmark::measure);
    }
}
