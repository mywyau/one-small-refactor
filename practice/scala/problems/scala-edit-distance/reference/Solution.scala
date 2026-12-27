class Solution {
  def minDistance(word1: String, word2: String): Int = {
    val costs: Array[Int] = Array.ofDim[Int](word2.length + 1)
    locally {
      var j = 0
      while (j < costs.length) {
        costs(j) = j
        j += 1
      }
    }
    locally {
      var i = 1
      while (i < word1.length + 1) {
        var diagonal: Int = costs(0)
        costs(0) = i
        locally {
          var j = 1
          while (j < word2.length + 1) {
            val above: Int = costs(j)
            if (word1(i - 1) == word2(j - 1)) {
              costs(j) = diagonal
            } else {
              costs(j) = 1 + math.min(diagonal, math.min(above, costs(j - 1)))
            }
            diagonal = above
            j += 1
          }
        }
        i += 1
      }
    }
    return costs(word2.length)
  }
}
