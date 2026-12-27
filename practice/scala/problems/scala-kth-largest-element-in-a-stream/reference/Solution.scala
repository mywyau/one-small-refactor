import scala.collection.mutable.PriorityQueue

class KthLargest(k: Int, nums: Array[Int]) {
  private val largest = PriorityQueue.empty[Int](Ordering.Int.reverse)
  nums.foreach(add)

  def add(value: Int): Int = {
    largest.enqueue(value)
    if (largest.size > k) {
      largest.dequeue()
    }
    largest.head
  }
}
