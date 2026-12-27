class Solution {
  def letterCombinations(digits: String): java.util.List[String] = {
    val result: java.util.List[String] = new java.util.ArrayList[String]()
    if (digits.length == 0) {
      return result
    }
    val letters: Array[String] = Array("abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz")
    return expand(digits, letters, 0, "", result)
  }

  private def expand(digits: String, letters: Array[String], index: Int, prefixValue: String, resultInput: java.util.List[String]): java.util.List[String] = {
    var result: java.util.List[String] = resultInput
    if (index == digits.length) {
      result.add(prefixValue)
      return result
    }
    val choices: String = letters(digits(index).toInt - '2'.toInt)
    locally {
      var choice = 0
      while (choice < choices.length) {
        result = expand(digits, letters, index + 1, prefixValue + choices.substring(choice, choice + 1), result)
        choice += 1
      }
    }
    return result
  }
}
