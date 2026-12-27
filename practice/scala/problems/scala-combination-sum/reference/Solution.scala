class Solution {
  def combinationSum(candidates: Array[Int], target: Int): java.util.List[java.util.List[java.lang.Integer]] = {
    return search(candidates, 0, target, new java.util.ArrayList[java.lang.Integer](), new java.util.ArrayList[java.util.List[java.lang.Integer]]())
  }

  private def search(candidates: Array[Int], first: Int, remaining: Int, pathInput: java.util.List[java.lang.Integer], resultInput: java.util.List[java.util.List[java.lang.Integer]]): java.util.List[java.util.List[java.lang.Integer]] = {
    val path: java.util.List[java.lang.Integer] = pathInput
    var result: java.util.List[java.util.List[java.lang.Integer]] = resultInput
    if (remaining == 0) {
      result.add(new java.util.ArrayList[java.lang.Integer](path))
      return result
    }
    locally {
      var index = first
      while (index < candidates.length) {
        val value: Int = candidates(index)
        if (value <= remaining) {
          path.add(value)
          result = search(candidates, index, remaining - value, path, result)
          path.remove(path.size() - 1)
        }
        index += 1
      }
    }
    return result
  }
}
