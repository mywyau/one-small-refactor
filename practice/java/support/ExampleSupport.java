import java.util.Arrays;

class ExampleSupport {
    interface Call<T, E extends Throwable> { T run(Object[] args) throws E; }
    interface Action<E extends Throwable> { void run(Object[] args) throws E; }

    static <T> T argument(T value) { return value; }

    static <T, E extends Throwable> T measureCall(Object[] args, Call<T, E> call) throws E {
        T result = call.run(args);
        finish(result);
        return result;
    }

    static <E extends Throwable> void measureAction(Object[] args, Action<E> call) throws E {
        call.run(args);
        // Void exercises often write their answer into the first array argument.
        Object updated = Arrays.stream(args).filter(value -> value != null && value.getClass().isArray())
                .findFirst().orElse(null);
        finish(updated);
    }

    private static void finish(Object result) {
        String wrapped = Arrays.deepToString(new Object[]{result});
        System.out.println(wrapped.substring(1, wrapped.length() - 1));
        System.exit(0);
    }

    public static void main(String[] args) throws Exception {
        try {
            Class.forName("Checks").getDeclaredMethod("main", String[].class).invoke(null, (Object) args);
        } catch (java.lang.reflect.InvocationTargetException error) {
            throw new IllegalStateException("The exercise example stopped before producing a result.", error.getCause());
        }
        throw new IllegalStateException("The exercise example did not call a solution method. Try a custom call in Debug inputs.");
    }
}
