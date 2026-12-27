class Solution {
  def partition(s: String): java.util.List[java.util.List[String]] = {
    return search(s, 0, new java.util.ArrayList[String](), new java.util.ArrayList[java.util.List[String]]())
  }

  private def search(s: String, start: Int, pathInput: java.util.List[String], resultInput: java.util.List[java.util.List[String]]): java.util.List[java.util.List[String]] = {
    val path: java.util.List[String] = pathInput
    var result: java.util.List[java.util.List[String]] = resultInput
    if (start == s.length) {
      result.add(new java.util.ArrayList[String](path))
      return result
    }
    locally {
      var end = start
      while (end < s.length) {
        if (palindrome(s, start, end)) {
          path.add(s.substring(start, end + 1))
          result = search(s, end + 1, path, result)
          path.remove(path.size() - 1)
        }
        end += 1
      }
    }
    return result
  }

  private def palindrome(s: String, start: Int, end: Int): Boolean = {
    var left: Int = start
    var right: Int = end
    while (left < right) {
      if (s(left) != s(right)) {
        return false
      }
      left += 1
      right -= 1
    }
    return true
  }
}
