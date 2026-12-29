class Solution {
  def addBinary(a: String, b: String): String = {
    val result: Array[Char] = Array.ofDim[Char](math.max(a.length, b.length) + 1)
    var write: Int = result.length
    var i: Int = a.length - 1
    var j: Int = b.length - 1
    var carry: Int = 0
    while (i >= 0 || j >= 0 || carry > 0) {
      var total: Int = carry
      if (i >= 0) {
        total += a(i).toInt - '0'.toInt
        i -= 1
      }
      if (j >= 0) {
        total += b(j).toInt - '0'.toInt
        j -= 1
      }
      write -= 1
      result(write) = ('0'.toInt + total % 2).toChar
      carry = total / 2
    }
    return new String(result, write, result.length - write)
  }
}
