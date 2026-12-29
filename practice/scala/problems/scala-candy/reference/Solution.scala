class Solution {
  def candy(ratings: Array[Int]): Int = {
    val minimums: Array[Int] = Array.ofDim[Int](ratings.length)
    locally {
      var index = 0
      while (index < ratings.length) {
        minimums(index) = 1
        if (index > 0 && ratings(index) > ratings(index - 1)) {
          minimums(index) = minimums(index - 1) + 1
        }
        index += 1
      }
    }
    var total: Int = 0
    locally {
      var index = ratings.length - 1
      while (index > -1) {
        if (index + 1 < ratings.length && ratings(index) > ratings(index + 1)) {
          minimums(index) = math.max(minimums(index), 1 + minimums(index + 1))
        }
        total += minimums(index)
        index -= 1
      }
    }
    return total
  }
}
