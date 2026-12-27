import scala.collection.mutable

class DetectSquares {
  private val columns = mutable.Map.empty[Int, mutable.Map[Int, Int]]

  def add(point: Array[Int]): Unit = {
    val column = columns.getOrElseUpdate(point(0), mutable.Map.empty)
    column(point(1)) = column.getOrElse(point(1), 0) + 1
  }

  def count(point: Array[Int]): Int = {
    val x = point(0)
    val y = point(1)
    var result = 0
    for (column <- columns.get(x); (otherY, frequency) <- column) {
      val side = otherY - y
      if (side != 0) {
        result += frequency * (oppositeCorners(x + side, y, otherY) + oppositeCorners(x - side, y, otherY))
      }
    }
    result
  }

  private def oppositeCorners(x: Int, y: Int, otherY: Int): Int = {
    columns.get(x).fold(0)(column => column.getOrElse(y, 0) * column.getOrElse(otherY, 0))
  }
}
