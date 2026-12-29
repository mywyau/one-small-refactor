class Solution {
  def lengthOfLastWord(s: String): Int = {
    var index: Int = s.length - 1
    while (index >= 0 && (s(index) == ' ')) {
      index -= 1
    }
    val end: Int = index
    while (index >= 0 && !(s(index) == ' ')) {
      index -= 1
    }
    return end - index
  }
}
