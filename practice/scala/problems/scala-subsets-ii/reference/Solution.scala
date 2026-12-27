class Solution {
  def subsetsWithDup(nums: Array[Int]): java.util.List[java.util.List[java.lang.Integer]] = {
    val sortedValues: Array[Int] = nums.clone()
    scala.util.Sorting.quickSort(sortedValues)
    return search(sortedValues, 0, new java.util.ArrayList[java.lang.Integer](), new java.util.ArrayList[java.util.List[java.lang.Integer]]())
  }

  private def search(nums: Array[Int], first: Int, pathInput: java.util.List[java.lang.Integer], resultInput: java.util.List[java.util.List[java.lang.Integer]]): java.util.List[java.util.List[java.lang.Integer]] = {
    val path: java.util.List[java.lang.Integer] = pathInput
    var result: java.util.List[java.util.List[java.lang.Integer]] = resultInput
    result.add(new java.util.ArrayList[java.lang.Integer](path))
    locally {
      var index = first
      while (index < nums.length) {
        if (index == first || nums(index) != nums(index - 1)) {
          path.add(nums(index))
          result = search(nums, index + 1, path, result)
          path.remove(path.size() - 1)
        }
        index += 1
      }
    }
    return result
  }
}
