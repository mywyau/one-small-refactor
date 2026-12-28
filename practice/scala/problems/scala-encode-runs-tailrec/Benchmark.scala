object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val expected = List.tabulate(256)(index => (index, index % 5 + 1))
    val values = expected.flatMap { case (value, count) => List.fill(count)(value) }
    BenchmarkSupport.measure(Solution.encodeRuns(values))(_ == expected)
  }
}
