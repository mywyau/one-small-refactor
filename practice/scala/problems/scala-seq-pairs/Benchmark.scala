object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val entries = Vector.tabulate(256)(index => index / 2)
    val expected = entries.zip(entries.tail)
    BenchmarkSupport.measure(Solution.adjacentPairs(entries))(_ == expected)
  }
}
