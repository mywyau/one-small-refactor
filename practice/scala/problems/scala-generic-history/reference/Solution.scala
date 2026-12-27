import scala.collection.mutable.ArrayBuffer

class History[T] {
  private val entries = ArrayBuffer.empty[T]

  def add(value: T): Unit = {
    entries += value
  }

  def get(index: Int): T = entries(index)
  def size(): Int = entries.size
}
