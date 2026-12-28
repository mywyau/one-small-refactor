object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val products = Map("order-1" -> "pen", "order-2" -> "sample", "order-3" -> "not-priced")
    val prices = Map("pen" -> 250, "sample" -> 0)
    val orders = List("order-1", "order-2", "order-3", "missing")
    val expected = List(Some(250), Some(0), None, None)
    BenchmarkSupport.measure(orders.map(Solution.priceFor(_, products, prices)))(_ == expected)
  }
}
