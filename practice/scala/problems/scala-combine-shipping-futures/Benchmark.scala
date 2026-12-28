object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    import scala.concurrent.{Await, ExecutionContext, Future}
    import scala.concurrent.duration.*
    given ExecutionContext = ExecutionContext.global
    val subtotal = Future.successful(1250)
    val shipping = Future.successful(300)
    val loadSubtotal = () => subtotal
    val loadShipping = () => shipping
    BenchmarkSupport.measure(Await.result(Solution.quoteCents(loadSubtotal, loadShipping), 3.seconds))(_ == 1550)
  }
}
