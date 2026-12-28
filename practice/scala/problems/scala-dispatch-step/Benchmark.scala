object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    import DeliveryState.*
    val states = List(AwaitingDispatch, InTransit("GB42"), Delivered, Returned("damaged seal"))
    val expected = List("Pack order", "Track GB42", "No action", "Review damaged seal")
    BenchmarkSupport.measure(states.map(Solution.nextStep))(_ == expected)
  }
}
