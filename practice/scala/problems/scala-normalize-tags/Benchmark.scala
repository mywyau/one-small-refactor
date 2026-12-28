object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val tags = List.fill(64)(List(" Scala ", "", " GO ", " Scala ")).flatten
    val expected = List.fill(64)(List("scala", "go", "scala")).flatten
    BenchmarkSupport.measure(Solution.normalizeTags(tags))(_ == expected)
  }
}
