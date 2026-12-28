object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    given Label[Int] with {
      def render(value: Int): String = s"#$value"
    }
    val items = List.range(0, 128)
    val expected = items.map(value => s"#$value").mkString(", ")
    BenchmarkSupport.measure(Solution.renderAll(items))(_ == expected)
  }
}
