class Solution {
  def partitionLabels(s: String): java.util.List[java.lang.Integer] = {
    val last: Array[Int] = Array.ofDim[Int](26)
    locally {
      var index = 0
      while (index < s.length) {
        last(s(index).toInt - 'a'.toInt) = index
        index += 1
      }
    }
    val result: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
    var start: Int = 0
    var end: Int = 0
    locally {
      var index = 0
      while (index < s.length) {
        end = math.max(end, last(s(index).toInt - 'a'.toInt))
        if (end == index) {
          result.add(end - start + 1)
          start = end + 1
        }
        index += 1
      }
    }
    return result
  }
}
