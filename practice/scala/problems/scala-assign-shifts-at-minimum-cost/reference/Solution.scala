class Solution {
  def minimumAssignmentCost(costs: Array[Array[Int]]): Int = {
    val size: Int = costs.length
    val count: Int = 1 << size
    val minimum: Array[Int] = Array.ofDim[Int](count)
    locally {
      var mask = 1
      while (mask < count) {
        minimum(mask) = 2147483647
        mask += 1
      }
    }
    locally {
      var mask = 0
      while (mask < count - 1) {
        var worker: Int = 0
        var bits: Int = mask
        while (bits > 0) {
          bits &= bits - 1
          worker += 1
        }
        locally {
          var shift = 0
          while (shift < size) {
            val bit: Int = 1 << shift
            if ((mask & bit) == 0) {
              val next: Int = mask | bit
              minimum(next) = math.min(minimum(next), minimum(mask) + costs(worker)(shift))
            }
            shift += 1
          }
        }
        mask += 1
      }
    }
    return minimum(count - 1)
  }
}
