class Solution {
  def convert(s: String, numRows: Int): String = {
    if (numRows == 1 || numRows >= s.length) {
      return s
    }
    val output: Array[Char] = Array.ofDim[Char](s.length)
    var written: Int = 0
    val period: Int = 2 * (numRows - 1)
    locally {
      var row = 0
      while (row < numRows) {
        var index: Int = row
        while (index < s.length) {
          output(written) = s(index)
          written += 1
          val diagonal: Int = index + period - 2 * row
          if (row > 0 && row < numRows - 1 && diagonal < s.length) {
            output(written) = s(diagonal)
            written += 1
          }
          index += period
        }
        row += 1
      }
    }
    return new String(output, 0, output.length - 0)
  }
}
