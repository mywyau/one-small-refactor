class Solution {
  def snakesAndLadders(board: Array[Array[Int]]): Int = {
    val size: Int = board.length
    val finish: Int = size * size
    val queue: Array[Int] = Array.ofDim[Int](finish)
    val distance: Array[Int] = Array.ofDim[Int](finish + 1)
    distance(1) = 1
    queue(0) = 1
    var read: Int = 0
    var end: Int = 1
    while (read < end) {
      val square: Int = queue(read)
      read += 1
      if (square == finish) {
        return distance(square) - 1
      }
      locally {
        var landing = square + 1
        while (landing < math.min(square + 6, finish) + 1) {
          val offset: Int = (landing - 1) / size
          var column: Int = (landing - 1) % size
          if (offset % 2 == 1) {
            column = size - 1 - column
          }
          var destination: Int = board(size - 1 - offset)(column)
          if (destination == -1) {
            destination = landing
          }
          if (distance(destination) == 0) {
            distance(destination) = distance(square) + 1
            queue(end) = destination
            end += 1
          }
          landing += 1
        }
      }
    }
    return -1
  }
}
