object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val initial = (0 until 128).map(index => s"item-$index" -> 3).toMap
    val changes = List.tabulate(128)(index => (s"item-$index", if (index % 2 == 0) -3 else 2))
    val expected = (1 until 128 by 2).map(index => s"item-$index" -> 5).toMap
    BenchmarkSupport.measure(Solution.applyChanges(initial, changes))(_ == expected)
  }
}
