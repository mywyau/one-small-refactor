class Solution {
  def countdown(start: Int, step: Int): Array[Int] = {
    val values = new Array[Int](start / step + 1)
    var index = 0
    var current = start
    while (current >= 0) {
      values(index) = current
      index += 1
      current -= step
    }
    values
  }
}
