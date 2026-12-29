class Solution {
  def construct(grid: Array[Array[Int]]): QuadNode = {
    val size: Int = grid.length
    val sums: Array[Array[Int]] = Array.ofDim[Int](size + 1, size + 1)
    locally {
      var row = 0
      while (row < size) {
        locally {
          var col = 0
          while (col < size) {
            sums(row + 1)(col + 1) = grid(row)(col) + sums(row)(col + 1) + sums(row + 1)(col) - sums(row)(col)
            col += 1
          }
        }
        row += 1
      }
    }
    return build(sums, 0, 0, size)
  }

  private def build(sums: Array[Array[Int]], row: Int, col: Int, size: Int): QuadNode = {
    val bottom: Int = row + size
    val right: Int = col + size
    val count: Int = sums(bottom)(right) - sums(row)(right) - sums(bottom)(col) + sums(row)(col)
    if (count == 0 || count == size * size) {
      return new QuadNode(count > 0, true)
    }
    val half: Int = size / 2
    val topLeft: QuadNode = build(sums, row, col, half)
    val topRight: QuadNode = build(sums, row, col + half, half)
    val bottomLeft: QuadNode = build(sums, row + half, col, half)
    val bottomRight: QuadNode = build(sums, row + half, col + half, half)
    return new QuadNode(false, false, topLeft, topRight, bottomLeft, bottomRight)
  }
}
