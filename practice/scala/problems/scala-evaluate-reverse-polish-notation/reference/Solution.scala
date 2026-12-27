class Solution {
  def evalRPN(tokens: Array[String]): Int = {
    val stack: Array[Int] = Array.ofDim[Int](tokens.length)
    var size: Int = 0
    for (token <- tokens) {
      if (token == "+" || token == "-" || token == "*" || token == "/") {
        val right: Int = stack(size - 1)
        val left: Int = stack(size - 2)
        size -= 1
        if (token == "+") {
          stack(size - 1) = left + right
        } else if (token == "-") {
          stack(size - 1) = left - right
        } else if (token == "*") {
          stack(size - 1) = left * right
        } else {
          stack(size - 1) = left / right
        }
      } else {
        val number = token.toInt
        stack(size) = number
        size += 1
      }
    }
    return stack(0)
  }
}
