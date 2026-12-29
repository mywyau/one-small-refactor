class Solution {
  def combine(n: Int, k: Int): java.util.List[java.util.List[java.lang.Integer]] = {
    return collect(n, k, 1, new java.util.ArrayList[java.lang.Integer](), new java.util.ArrayList[java.util.List[java.lang.Integer]]())
  }

  private def collect(n: Int, remaining: Int, start: Int, path: java.util.List[java.lang.Integer], result: java.util.List[java.util.List[java.lang.Integer]]): java.util.List[java.util.List[java.lang.Integer]] = {
    var output: java.util.List[java.util.List[java.lang.Integer]] = result
    val current: java.util.List[java.lang.Integer] = path
    if (remaining == 0) {
      output.add(new java.util.ArrayList[java.lang.Integer](current))
      return output
    }
    locally {
      var value = start
      while (value < n - remaining + 2) {
        current.add(value)
        output = collect(n, remaining - 1, value + 1, current, output)
        current.remove(current.size() - 1)
        value += 1
      }
    }
    return output
  }
}
