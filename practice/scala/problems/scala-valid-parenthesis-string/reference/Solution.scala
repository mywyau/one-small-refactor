class Solution {
  def checkValidString(s: String): Boolean = {
    var minimum: Int = 0
    var maximum: Int = 0
    locally {
      var i = 0
      while (i < s.length) {
        val token: Char = s(i)
        if (token == '(') {
          minimum += 1
          maximum += 1
        } else if (token == ')') {
          minimum -= 1
          maximum -= 1
        } else {
          minimum -= 1
          maximum += 1
        }
        if (maximum < 0) {
          return false
        }
        minimum = math.max(0, minimum)
        i += 1
      }
    }
    return minimum == 0
  }
}
