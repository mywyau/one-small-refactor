import java.nio.file.{Files, Path}

object TimedChecks {
  def main(args: Array[String]): Unit = {
    val start = System.nanoTime()
    Checks.main(args)
    val elapsed = System.nanoTime() - start
    Files.writeString(Path.of(sys.env("OSR_CHECK_TIMING_FILE")), elapsed.toString)
  }
}
