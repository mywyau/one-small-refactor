object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val items = List.tabulate(128)(index => BasketItem(s"item-$index", 2))
    val basket = Basket(items, Some("WELCOME"))
    val expected = Basket(items.updated(127, BasketItem("item-127", 5)), Some("WELCOME"))
    BenchmarkSupport.measure(Solution.changeQuantity(basket, "item-127", 5))(_ == expected)
  }
}
