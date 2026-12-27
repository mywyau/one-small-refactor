class Solution {
  def permute(nums: Array[Int]): java.util.List[java.util.List[java.lang.Integer]] = {
    val used: Array[Boolean] = Array.ofDim[Boolean](nums.length)
    return search(nums, used, new java.util.ArrayList[java.lang.Integer](), new java.util.ArrayList[java.util.List[java.lang.Integer]]())
  }

  private def search(nums: Array[Int], used: Array[Boolean], pathInput: java.util.List[java.lang.Integer], resultInput: java.util.List[java.util.List[java.lang.Integer]]): java.util.List[java.util.List[java.lang.Integer]] = {
    val path: java.util.List[java.lang.Integer] = pathInput
    var result: java.util.List[java.util.List[java.lang.Integer]] = resultInput
    if (path.size() == nums.length) {
      result.add(new java.util.ArrayList[java.lang.Integer](path))
      return result
    }
    locally {
      var index = 0
      while (index < nums.length) {
        if (!used(index)) {
          used(index) = true
          path.add(nums(index))
          result = search(nums, used, path, result)
          path.remove(path.size() - 1)
          used(index) = false
        }
        index += 1
      }
    }
    return result
  }
}
