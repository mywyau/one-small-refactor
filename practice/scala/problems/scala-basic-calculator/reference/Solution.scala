class Solution {
  def calculate(s: String): Int = {
    val totals: Array[Int] = Array.ofDim[Int](s.length)
    val signs: Array[Int] = Array.ofDim[Int](s.length)
    var depth: Int = 0
    var total: Int = 0
    var sign: Int = 1
    var index: Int = 0
    while (index < s.length) {
      val token: Char = s(index)
      if (token.isDigit) {
        var number: Int = 0
        while (index < s.length && s(index).isDigit) {
          number = number * 10 + s(index).toInt - '0'.toInt
          index += 1
        }
        total += sign * number
      } else {
        if (token == '+') {
          sign = 1
        } else if (token == '-') {
          sign = -1
        } else if (token == '(') {
          totals(depth) = total
          signs(depth) = sign
          depth += 1
          total = 0
          sign = 1
        } else if (token == ')') {
          depth -= 1
          total = totals(depth) + signs(depth) * total
        }
        index += 1
      }
    }
    return total
  }
}
