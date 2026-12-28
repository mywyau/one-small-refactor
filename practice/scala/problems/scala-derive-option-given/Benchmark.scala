object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    import Solution.given
    given Label[Int] with {
      def render(value: Int): String = s"id=$value"
    }
    val values: List[Option[Option[Int]]] = List(Some(Some(7)), Some(None), None, Some(Some(0)))
    val expected = List("id=7", "(missing)", "(missing)", "id=0")
    BenchmarkSupport.measure {
      val label = summon[Label[Option[Option[Int]]]]
      values.map(label.render)
    }(_ == expected)
  }
}
