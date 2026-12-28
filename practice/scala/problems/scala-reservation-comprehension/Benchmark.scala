object Benchmark {
  def main(args: Array[String]): Unit = BenchmarkSupport.run {
    val names = Map("hall" -> "Assembly Hall", "room" -> "Reading Room", "studio" -> "Studio")
    val seats = Map("hall" -> 5, "room" -> 0)
    val venues = List("hall", "room", "studio", "missing")
    val expected = List(Some(Reservation("Assembly Hall", 5)), None, None, None)
    BenchmarkSupport.measure(venues.map(Solution.reserve(_, names, seats)))(_ == expected)
  }
}
