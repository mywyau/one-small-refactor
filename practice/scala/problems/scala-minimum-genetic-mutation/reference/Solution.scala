class Solution {
  def minMutation(startGene: String, endGene: String, bank: Array[String]): Int = {
    if (startGene == endGene) {
      return 0
    }
    val queue: Array[String] = Array.ofDim[String](bank.length + 1)
    val distances: Array[Int] = Array.ofDim[Int](bank.length + 1)
    val used: Array[Boolean] = Array.ofDim[Boolean](bank.length)
    queue(0) = startGene
    var read: Int = 0
    var end: Int = 1
    while (read < end) {
      val gene: String = queue(read)
      val distance: Int = distances(read)
      read += 1
      locally {
        var index = 0
        while (index < bank.length) {
          if (!used(index) && adjacent(gene, bank(index))) {
            if (bank(index) == endGene) {
              return distance + 1
            }
            used(index) = true
            queue(end) = bank(index)
            distances(end) = distance + 1
            end += 1
          }
          index += 1
        }
      }
    }
    return -1
  }

  private def adjacent(a: String, b: String): Boolean = {
    var changes: Int = 0
    locally {
      var index = 0
      while (index < a.length) {
        if (a(index) != b(index)) {
          changes += 1
        }
        index += 1
      }
    }
    return changes == 1
  }
}
