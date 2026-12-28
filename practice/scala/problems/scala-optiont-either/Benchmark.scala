object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val present = OptionT[String, Int](Right(Some(5)))
    val next = (value: Int) => OptionT[String, Int](Right(Some(value + 3)))
    val render = (value: Int) => s"value=$value"
    BenchmarkSupport.measure(present.flatMap(next).map(render).value)(_ == Right(Some("value=8")))
  }
}
