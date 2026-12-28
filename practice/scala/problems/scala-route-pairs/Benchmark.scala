object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val origins = List.tabulate(24)(index => s"stop-$index")
    val destinations = origins.reverse
    val expected = origins.flatMap(from => destinations.filter(_ != from).map(to => (from, to)))
    BenchmarkSupport.measure(Solution.routes(origins, destinations))(_ == expected)
  }
}
