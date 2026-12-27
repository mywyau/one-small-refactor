class Solution {
  def countSharedReadings(first: Array[Int], second: Array[Int]): Int = {
    var firstIndex = 0
    var secondIndex = 0
    var matches = 0
    while (firstIndex < first.length && secondIndex < second.length) {
      if (first(firstIndex) < second(secondIndex)) {
        firstIndex += 1
      } else if (first(firstIndex) > second(secondIndex)) {
        secondIndex += 1
      } else {
        matches += 1
        firstIndex += 1
        secondIndex += 1
      }
    }
    matches
  }
}
