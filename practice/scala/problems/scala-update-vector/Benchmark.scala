object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val slots = Vector.tabulate(128)(index => s"slot-$index")
    val expected = slots.updated(95, "assigned")
    BenchmarkSupport.measure(Solution.replaceSlot(slots, 95, "assigned"))(_.contains(expected))
  }
}
