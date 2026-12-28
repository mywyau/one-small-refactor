import java.nio.file.{Files, Path}

object BenchmarkSupport {
  def measure[A](solve: => A)(correct: A => Boolean): Long = {
    val start = System.nanoTime()
    val result = solve
    val elapsed = System.nanoTime() - start
    require(correct(result), "Incorrect result in the benchmark scenario.")
    elapsed
  }

  def run(scenario: => Long): Unit = {
    for (_ <- 1 to 5) scenario
    val results = List(1, 2, 4).map { repetitions =>
      val times = List.fill(5)(List.fill(repetitions)(scenario).sum).sorted
      s"""{"size":$repetitions,"medianMs":${times(2) / 1000000.0}}"""
    }.mkString("[", ",", "]")

    sys.env.get("OSR_BENCHMARK_FILE").filter(_.nonEmpty) match {
      case Some(file) => Files.writeString(Path.of(file), results)
      case None => System.out.println(results)
    }
  }
}
