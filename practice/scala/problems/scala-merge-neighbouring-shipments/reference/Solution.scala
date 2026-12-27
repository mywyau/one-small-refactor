class Solution {
  def minimumMergeCost(weights: Array[Int]): Int = {
    val count: Int = weights.length
    if (count < 2) {
      return 0
    }
    val prefixSums: Array[Int] = Array.ofDim[Int](count + 1)
    locally {
      var index = 0
      while (index < count) {
        prefixSums(index + 1) = prefixSums(index) + weights(index)
        index += 1
      }
    }
    val costs: Array[Array[Int]] = Array.ofDim[Int](count, count)
    locally {
      var length = 2
      while (length < count + 1) {
        locally {
          var left = 0
          while (left < count - length + 1) {
            val right: Int = left + length - 1
            val weight: Int = prefixSums(right + 1) - prefixSums(left)
            var best: Int = 2147483647
            locally {
              var split = left
              while (split < right) {
                best = math.min(best, costs(left)(split) + costs(split + 1)(right) + weight)
                split += 1
              }
            }
            costs(left)(right) = best
            left += 1
          }
        }
        length += 1
      }
    }
    return costs(0)(count - 1)
  }
}
