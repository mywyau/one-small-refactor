object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val primary: PartialFunction[String, String] = { case "ship" => "Send"; case "silent" => "" }
    val fallback: PartialFunction[String, String] = { case "ship" => "Queue"; case "return" => "Inspect" }
    val tokens = List.fill(64)(List("return", "unknown", "ship", "silent")).flatten
    val expected = List.fill(64)(List("Inspect", "Send", "")).flatten
    BenchmarkSupport.measure(Solution.actions(tokens, primary, fallback))(_ == expected)
  }
}
