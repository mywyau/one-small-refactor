import scala.collection.mutable.PriorityQueue

class MedianFinder {
  private val lower = PriorityQueue.empty[Int]
  private val upper = PriorityQueue.empty[Int](Ordering.Int.reverse)

  def addNum(num: Int): Unit = {
    if (lower.isEmpty || num <= lower.head) {
      lower.enqueue(num)
    } else {
      upper.enqueue(num)
    }
    if (lower.size > upper.size + 1) {
      upper.enqueue(lower.dequeue())
    } else if (upper.size > lower.size) {
      lower.enqueue(upper.dequeue())
    }
  }

  def findMedian(): Double = {
    if (lower.size > upper.size) lower.head.toDouble
    else (lower.head.toDouble + upper.head) / 2.0
  }
}
