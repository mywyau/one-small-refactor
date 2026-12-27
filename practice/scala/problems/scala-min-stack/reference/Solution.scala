import scala.collection.mutable.ArrayBuffer

class MinStack {
  private case class Entry(value: Int, minimum: Int)
  private val entries = ArrayBuffer.empty[Entry]

  def push(value: Int): Unit = {
    val minimum = entries.lastOption.fold(value)(entry => math.min(value, entry.minimum))
    entries += Entry(value, minimum)
  }

  def pop(): Unit = {
    entries.remove(entries.size - 1)
  }

  def top(): Int = entries.last.value

  def getMin(): Int = entries.last.minimum
}
