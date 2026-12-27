class Solution {
  def combinationSum2(candidates: Array[Int], target: Int): java.util.List[java.util.List[java.lang.Integer]] = {
    val sortedValues: Array[Int] = candidates.clone()
    scala.util.Sorting.quickSort(sortedValues)
    return search(sortedValues, 0, target, new java.util.ArrayList[java.lang.Integer](), new java.util.ArrayList[java.util.List[java.lang.Integer]]())
  }

  private def search(values: Array[Int], first: Int, remaining: Int, pathInput: java.util.List[java.lang.Integer], resultInput: java.util.List[java.util.List[java.lang.Integer]]): java.util.List[java.util.List[java.lang.Integer]] = {
    val path: java.util.List[java.lang.Integer] = pathInput
    var result: java.util.List[java.util.List[java.lang.Integer]] = resultInput
    if (remaining == 0) {
      result.add(new java.util.ArrayList[java.lang.Integer](path))
      return result
    }
    var index: Int = first
    while (index < values.length && values(index) <= remaining) {
      if (index == first || values(index) != values(index - 1)) {
        path.add(values(index))
        result = search(values, index + 1, remaining - values(index), path, result)
        path.remove(path.size() - 1)
      }
      index += 1
    }
    return result
  }
}
