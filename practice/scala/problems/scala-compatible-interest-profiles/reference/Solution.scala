class Solution {
  def countCompatibleProfiles(profiles: Array[Int], availableMasks: Array[Int]): Array[Int] = {
    val counts: Array[Int] = Array.ofDim[Int](1 << 16)
    for (profile <- profiles) {
      counts(profile) += 1
    }
    locally {
      var bit = 0
      while (bit < 16) {
        val flag: Int = 1 << bit
        locally {
          var mask = 0
          while (mask < counts.length) {
            if ((mask & flag) != 0) {
              counts(mask) += counts(mask ^ flag)
            }
            mask += 1
          }
        }
        bit += 1
      }
    }
    val results: Array[Int] = Array.ofDim[Int](availableMasks.length)
    locally {
      var index = 0
      while (index < results.length) {
        results(index) = counts(availableMasks(index))
        index += 1
      }
    }
    return results
  }
}
