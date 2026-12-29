class Solution {
  def canConstruct(ransomNote: String, magazine: String): Boolean = {
    val counts: Array[Int] = Array.ofDim[Int](26)
    val a: Int = 'a'.toInt
    locally {
      var index = 0
      while (index < magazine.length) {
        counts(magazine(index).toInt - a) += 1
        index += 1
      }
    }
    locally {
      var index = 0
      while (index < ransomNote.length) {
        val letter: Int = ransomNote(index).toInt - a
        if (counts(letter) == 0) {
          return false
        }
        counts(letter) -= 1
        index += 1
      }
    }
    return true
  }
}
