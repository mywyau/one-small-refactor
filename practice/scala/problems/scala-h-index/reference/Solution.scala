class Solution {
  def hIndex(citations: Array[Int]): Int = {
    val papers: Int = citations.length
    val counts: Array[Int] = Array.ofDim[Int](papers + 1)
    for (value <- citations) {
      counts(math.min(value, papers)) += 1
    }
    var atLeast: Int = 0
    locally {
      var h = papers
      while (h > -1) {
        atLeast += counts(h)
        if (atLeast >= h) {
          return h
        }
        h -= 1
      }
    }
    return 0
  }
}
