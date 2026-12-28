object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val requested = (0 until 128).map(index => s"permission-$index").toSet
    val granted = (64 until 192).map(index => s"permission-$index").toSet
    val expected = (64 until 128).map(index => s"permission-$index").toSet
    BenchmarkSupport.measure(Solution.commonPermissions(requested, granted))(_ == expected)
  }
}
