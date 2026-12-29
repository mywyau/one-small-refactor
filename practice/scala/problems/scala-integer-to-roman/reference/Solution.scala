class Solution {
  def intToRoman(num: Int): String = {
    val values: Array[Int] = Array(1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1)
    val symbols: Array[String] = Array("M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I")
    var remaining: Int = num
    var result: String = ""
    locally {
      var index = 0
      while (index < values.length) {
        while (remaining >= values(index)) {
          result = result + symbols(index)
          remaining -= values(index)
        }
        index += 1
      }
    }
    return result
  }
}
