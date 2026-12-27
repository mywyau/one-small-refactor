import scala.collection.mutable

class TimeMap {
  private case class Entry(timestamp: Int, value: String)
  private val history = mutable.Map.empty[String, mutable.ArrayBuffer[Entry]]

  def set(key: String, value: String, timestamp: Int): Unit = {
    history.getOrElseUpdate(key, mutable.ArrayBuffer.empty) += Entry(timestamp, value)
  }

  def get(key: String, timestamp: Int): String = {
    val entries = history.getOrElse(key, mutable.ArrayBuffer.empty)
    var low = 0
    var high = entries.size
    while (low < high) {
      val mid = low + (high - low) / 2
      if (entries(mid).timestamp <= timestamp) {
        low = mid + 1
      } else {
        high = mid
      }
    }
    if (low == 0) "" else entries(low - 1).value
  }
}
