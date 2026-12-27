class Solution {
  def generateParenthesis(n: Int): java.util.List[String] = {
    return build("", n, n, new java.util.ArrayList[String]())
  }

  private def build(prefixValue: String, opens: Int, closes: Int, resultInput: java.util.List[String]): java.util.List[String] = {
    var result: java.util.List[String] = resultInput
    if (opens == 0 && closes == 0) {
      result.add(prefixValue)
      return result
    }
    if (opens > 0) {
      result = build(prefixValue + "(", opens - 1, closes, result)
    }
    if (closes > opens) {
      result = build(prefixValue + ")", opens, closes - 1, result)
    }
    return result
  }
}
