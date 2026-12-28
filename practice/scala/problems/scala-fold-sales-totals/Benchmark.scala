object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val batch = List(Sale("books", 180), Sale("pens", 45), Sale("books", -40))
    val sales = List.fill(128)(batch).flatten
    val expected = Map("books" -> 17920L, "pens" -> 5760L)
    BenchmarkSupport.measure(Solution.totals(sales))(_ == expected)
  }
}
