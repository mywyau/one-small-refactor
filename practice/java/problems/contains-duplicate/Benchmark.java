import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.StringJoiner;

class Benchmark {
    private static long measure(int size) {
        int[] nums = new int[size];
        for (int i = 0; i < size; i++) nums[i] = i * 7919 % size;
        Solution solution = new Solution();

        long start = System.nanoTime();
        boolean answer = solution.containsDuplicate(nums);
        long elapsed = System.nanoTime() - start;
        if (answer) throw new AssertionError("Incorrect result at input size " + size);
        return elapsed;
    }

    public static void main(String[] args) throws Exception {
        for (int i = 0; i < 5; i++) measure(1024);
        StringJoiner results = new StringJoiner(",", "[", "]");
        for (int size : new int[]{1024, 2048, 4096}) {
            long[] times = new long[5];
            for (int i = 0; i < times.length; i++) times[i] = measure(size);
            Arrays.sort(times);
            results.add("{\"size\":" + size + ",\"medianMs\":" + times[2] / 1_000_000.0 + "}");
        }

        String file = System.getenv("OSR_BENCHMARK_FILE");
        if (file == null || file.isEmpty()) System.out.println(results);
        else Files.writeString(Path.of(file), results.toString());
    }
}
