object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val steps: List[Int => Int] = List.fill(64)((n: Int) => n + 2)
    val inputs = List.range(0, 16)
    val expected = inputs.map(_ + 128)
    BenchmarkSupport.measure {
      val pipeline = Solution.composeAll(steps)
      inputs.map(pipeline)
    }(_ == expected)
  }
}
