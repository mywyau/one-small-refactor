object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val deltas = List.fill(2048)(1)
    BenchmarkSupport.measure(Solution.firstAtLeast(deltas, 2048L))(_.contains(2047))
  }
}
