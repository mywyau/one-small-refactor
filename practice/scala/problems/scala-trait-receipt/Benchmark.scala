object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val receipt = Receipt("A42", 1250)
    BenchmarkSupport.measure((receipt.receiptText, receipt.reference))(_ == ("Total: 1250 cents", "Receipt #A42"))
  }
}
