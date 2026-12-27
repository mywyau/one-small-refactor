import scala.collection.mutable

class Solution {
  def topKFrequent(nums: Array[Int], k: Int): Array[Int] = {
    val frequencies = mutable.Map.empty[Int, Int]
    for (value <- nums) {
      frequencies(value) = frequencies.getOrElse(value, 0) + 1
    }

    val buckets = Array.fill(nums.length + 1)(mutable.ArrayBuffer.empty[Int])
    for ((value, count) <- frequencies) {
      buckets(count) += value
    }

    buckets.reverseIterator.flatten.take(k).toArray
  }
}
