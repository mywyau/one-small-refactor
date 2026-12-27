class Solution {
  def leastInterval(tasks: Array[Char], n: Int): Int = {
    val counts: Array[Int] = Array.ofDim[Int](26)
    for (task <- tasks) {
      counts(task.toInt - 'A'.toInt) += 1
    }
    var mostFrequent: Int = 0
    var tied: Int = 0
    for (count <- counts) {
      if (count > mostFrequent) {
        mostFrequent = count
        tied = 1
      } else if (count == mostFrequent) {
        tied += 1
      }
    }
    if (mostFrequent == 0) {
      return 0
    }
    return math.max(tasks.length, (mostFrequent - 1) * (n + 1) + tied)
  }
}
