object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val discounts = Map("SAVE200" -> 200, "COVER" -> 900)
    val codes = List(None, Some("SAVE200"), Some("COVER"), Some("missing"))
    val expected = List(Right(650), Right(450), Right(0), Left("Unknown discount"))
    BenchmarkSupport.measure(codes.map(Solution.totalFor(650, _, discounts)))(_ == expected)
  }
}
