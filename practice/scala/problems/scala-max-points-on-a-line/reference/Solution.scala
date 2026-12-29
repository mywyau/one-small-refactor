import scala.collection.mutable

class Solution {
  def maxPoints(points: Array[Array[Int]]): Int = {
    var best: Int = 0
    locally {
      var anchor = 0
      while (anchor < points.length) {
        val slopes: mutable.Map[String, Int] = mutable.Map.empty[String, Int]
        best = math.max(best, 1)
        locally {
          var index = anchor + 1
          while (index < points.length) {
            var dx: Int = points(index)(0) - points(anchor)(0)
            var dy: Int = points(index)(1) - points(anchor)(1)
            val divisor: Int = gcd(math.abs(dx), math.abs(dy))
            dx = dx / divisor
            dy = dy / divisor
            if (dx < 0 || dx == 0 && dy < 0) {
              dx = -dx
              dy = -dy
            }
            val key: String = dx.toString + ":" + dy.toString
            val count: Int = slopes.getOrElse(key, 0) + 1
            slopes(key) = count
            best = math.max(best, count + 1)
            index += 1
          }
        }
        anchor += 1
      }
    }
    return best
  }

  private def gcd(a: Int, b: Int): Int = {
    var first: Int = a
    var second: Int = b
    while (second != 0) {
      val remainder: Int = first % second
      first = second
      second = remainder
    }
    return first
  }
}
