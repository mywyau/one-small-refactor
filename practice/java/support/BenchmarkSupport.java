import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.StringJoiner;
import java.util.function.IntToLongFunction;

class BenchmarkSupport {
    @FunctionalInterface
    interface Task<T, E extends Throwable> { T run(Object[] values) throws E; }

    @FunctionalInterface
    interface Action<E extends Throwable> { void run(Object[] values) throws E; }

    private static long elapsed;
    private static int measuredCalls;

    static <T> T argument(T value) { return value; }

    static <T, E extends Throwable> T measureCall(Object[] values, Task<T, E> call) throws E {
        long start = System.nanoTime();
        try {
            return call.run(values);
        } finally {
            elapsed += System.nanoTime() - start;
            measuredCalls++;
        }
    }

    static <E extends Throwable> void measureAction(Object[] values, Action<E> action) throws E {
        long start = System.nanoTime();
        try {
            action.run(values);
        } finally {
            elapsed += System.nanoTime() - start;
            measuredCalls++;
        }
    }

    public static void main(String[] args) throws Exception {
        var checks = Class.forName("Checks").getDeclaredMethod("main", String[].class);
        run(repetitions -> {
            elapsed = 0;
            measuredCalls = 0;
            try {
                for (int i = 0; i < repetitions; i++) checks.invoke(null, (Object) new String[0]);
            } catch (java.lang.reflect.InvocationTargetException failure) {
                throw new IllegalStateException("The exercise checks failed during the benchmark.", failure.getCause());
            } catch (ReflectiveOperationException failure) {
                throw new IllegalStateException("Could not run the exercise checks.", failure);
            }
            if (measuredCalls == 0) throw new IllegalStateException("The checks did not call a measurable solution method.");
            return elapsed;
        }, new int[]{1, 2, 4});
    }

    static void run(IntToLongFunction measure) throws Exception {
        run(measure, new int[]{1024, 2048, 4096});
    }

    static void run(IntToLongFunction measure, int[] sizes) throws Exception {
        for (int i = 0; i < 5; i++) measure.applyAsLong(sizes[0]);
        StringJoiner results = new StringJoiner(",", "[", "]");
        for (int size : sizes) {
            long[] times = new long[5];
            for (int i = 0; i < times.length; i++) times[i] = measure.applyAsLong(size);
            Arrays.sort(times);
            results.add("{\"size\":" + size + ",\"medianMs\":" + times[2] / 1_000_000.0 + "}");
        }

        String file = System.getenv("OSR_BENCHMARK_FILE");
        if (file == null || file.isEmpty()) System.out.println(results);
        else Files.writeString(Path.of(file), results.toString());
    }
}
