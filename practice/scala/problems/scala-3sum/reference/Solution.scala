class Solution {
  def threeSum(nums: Array[Int]): java.util.List[java.util.List[java.lang.Integer]] = {
    val sortedValues: Array[Int] = nums.clone()
    scala.util.Sorting.quickSort(sortedValues)
    val triplets: java.util.List[java.util.List[java.lang.Integer]] = new java.util.ArrayList[java.util.List[java.lang.Integer]]()
    locally {
      var index = 0
      while (index < sortedValues.length - 2) {
        val first: Int = sortedValues(index)
        if (first <= 0 && (index == 0 || sortedValues(index - 1) != first)) {
          var left: Int = index + 1
          var right: Int = sortedValues.length - 1
          while (left < right) {
            val total: Long = first.toLong + sortedValues(left).toLong + sortedValues(right).toLong
            if (total < 0) {
              left += 1
            } else if (total > 0) {
              right -= 1
            } else {
              val triplet: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
              triplet.add(first)
              triplet.add(sortedValues(left))
              triplet.add(sortedValues(right))
              triplets.add(triplet)
              left += 1
              right -= 1
              while (left < right && sortedValues(left) == sortedValues(left - 1)) {
                left += 1
              }
              while (left < right && sortedValues(right) == sortedValues(right + 1)) {
                right -= 1
              }
            }
          }
        }
        index += 1
      }
    }
    return triplets
  }
}
