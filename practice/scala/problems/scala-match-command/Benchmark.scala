object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val commands = List(List("open", "notes"), List("open", " "), List("tag", "fp", "fp"), Nil)
    val expected = List("Open notes", "Invalid command", "Tags fp, fp", "No command")
    BenchmarkSupport.measure(commands.map(Solution.describe))(_ == expected)
  }
}
