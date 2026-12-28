object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    import SensorEvent.*
    val batch = List(Measurement("a", 10), Status("b", true), Measurement("b", 9), Measurement("c", 11))
    val events = List.fill(64)(batch).flatten
    val expected = List.fill(64)(List("a", "c")).flatten
    BenchmarkSupport.measure(Solution.highReadings(events, 10))(_ == expected)
  }
}
