object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    import scala.concurrent.{Await, ExecutionContext, Future}
    import scala.concurrent.duration.*
    given ExecutionContext = ExecutionContext.global
    val present = FutureEither[String, Int](Future.successful(Right(5)))
    val next = (value: Int) => FutureEither[String, Int](Future.successful(Right(value + 3)))
    val render = (value: Int) => s"value=$value"
    BenchmarkSupport.measure(Await.result(present.flatMap(next).map(render).value, 3.seconds))(_ == Right("value=8"))
  }
}
