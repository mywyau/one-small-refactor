object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    import scala.concurrent.{Await, ExecutionContext, Future}
    import scala.concurrent.duration.*
    given ExecutionContext = ExecutionContext.global
    val profile = Future.failed[String](MissingProfile("42"))
    val backup = Future.successful("Guest")
    val fallback = () => backup
    BenchmarkSupport.measure(Await.result(Solution.displayName(profile, fallback), 3.seconds))(_ == "Guest")
  }
}
