class Solution {
  def maximumCoverageScore(scores: Array[Int], links: Array[Array[Int]]): Int = {
    if (scores.length == 0) {
      return 0
    }
    val degrees: Array[Int] = Array.ofDim[Int](scores.length)
    for (link <- links) {
      degrees(link(0)) += 1
      degrees(link(1)) += 1
    }
    val neighbours: Array[Array[Int]] = Array.ofDim[Int](scores.length, 0)
    locally {
      var building = 0
      while (building < scores.length) {
        neighbours(building) = Array.ofDim[Int](degrees(building))
        degrees(building) = 0
        building += 1
      }
    }
    for (link <- links) {
      val left: Int = link(0)
      val right: Int = link(1)
      neighbours(left)(degrees(left)) = right
      neighbours(right)(degrees(right)) = left
      degrees(left) += 1
      degrees(right) += 1
    }
    val use: Array[Int] = Array.ofDim[Int](scores.length)
    val skip: Array[Int] = Array.ofDim[Int](scores.length)
    visit(0, -1, scores, neighbours, use, skip)
    return math.max(use(0), skip(0))
  }

  private def visit(building: Int, parent: Int, scores: Array[Int], neighbours: Array[Array[Int]], use: Array[Int], skip: Array[Int]): Unit = {
    use(building) = scores(building)
    for (child <- neighbours(building)) {
      if (child != parent) {
        visit(child, building, scores, neighbours, use, skip)
        use(building) += skip(child)
        skip(building) += math.max(use(child), skip(child))
      }
    }
  }
}
