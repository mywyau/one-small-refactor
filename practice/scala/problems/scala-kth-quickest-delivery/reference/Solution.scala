class Solution {
  def kthFastest(times: Array[Int], k: Int): Int = {
    val values: Array[Int] = times.clone()
    scala.util.Sorting.quickSort(values)
    return values(k - 1)
  }
}
