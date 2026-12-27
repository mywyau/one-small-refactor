import java.nio.file.Files;
import java.nio.file.Path;

class TimedChecks {
    public static void main(String[] args) throws Throwable {
        long start = System.nanoTime();
        Checks.main(args);
        long elapsed = System.nanoTime() - start;
        Files.writeString(Path.of(System.getenv("OSR_CHECK_TIMING_FILE")), Long.toString(elapsed));
    }
}
