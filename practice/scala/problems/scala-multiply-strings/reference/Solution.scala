class Solution {
  def multiply(num1: String, num2: String): String = {
    val digits: Array[Int] = Array.ofDim[Int](num1.length + num2.length)
    val zero: Int = '0'.toInt
    locally {
      var i = num1.length - 1
      while (i > -1) {
        locally {
          var j = num2.length - 1
          while (j > -1) {
            val product: Int = (num1(i).toInt - zero) * (num2(j).toInt - zero)
            val index: Int = i + j + 1
            val total: Int = digits(index) + product
            digits(index) = total % 10
            digits(index - 1) += total / 10
            j -= 1
          }
        }
        i -= 1
      }
    }
    var start: Int = 0
    while (start + 1 < digits.length && digits(start) == 0) {
      start += 1
    }
    val output: Array[Char] = Array.ofDim[Char](digits.length - start)
    locally {
      var i = start
      while (i < digits.length) {
        output(i - start) = (digits(i) + zero).toChar
        i += 1
      }
    }
    return new String(output, 0, output.length - 0)
  }
}
