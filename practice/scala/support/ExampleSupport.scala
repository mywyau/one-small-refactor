object BenchmarkSupport {
  def run(scenario: => Long): Unit = {
    scenario
  }

  def measure[A](solve: => A)(correct: A => Boolean): Long = {
    val wrapped = java.util.Arrays.deepToString(Array[AnyRef](solve.asInstanceOf[AnyRef]))
    println(wrapped.substring(1, wrapped.length - 1))
    0L
  }
}
