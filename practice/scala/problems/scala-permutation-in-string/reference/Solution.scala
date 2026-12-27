class Solution {
  def checkInclusion(s1: String, s2: String): Boolean = {
    val width: Int = s1.length
    if (width > s2.length) {
      return false
    }
    if (width == 0) {
      return true
    }
    val difference: Array[Int] = Array.ofDim[Int](26)
    locally {
      var i = 0
      while (i < width) {
        val index: Int = s1(i).toInt - 'a'.toInt
        difference(index) += 1
        i += 1
      }
    }
    locally {
      var right = 0
      while (right < s2.length) {
        val incoming: Int = s2(right).toInt - 'a'.toInt
        difference(incoming) -= 1
        if (right >= width) {
          val outgoing: Int = s2(right - width).toInt - 'a'.toInt
          difference(outgoing) += 1
        }
        if (right + 1 >= width && allZero(difference)) {
          return true
        }
        right += 1
      }
    }
    return false
  }

  private def allZero(counts: Array[Int]): Boolean = {
    locally {
      val iterator = counts.iterator
      while (iterator.hasNext) {
        val count = iterator.next()
        if (count != 0) {
          return false
        }
      }
    }
    return true
  }
}
