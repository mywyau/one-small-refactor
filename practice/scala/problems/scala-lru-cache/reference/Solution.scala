import scala.collection.mutable

class LRUCache(capacity: Int) {
  private val entries = mutable.LinkedHashMap.empty[Int, Int]

  def get(key: Int): Int = {
    entries.remove(key) match {
      case Some(value) =>
        entries(key) = value
        value
      case None => -1
    }
  }

  def put(key: Int, value: Int): Unit = {
    entries.remove(key)
    entries(key) = value
    if (entries.size > capacity) {
      entries.remove(entries.head._1)
    }
  }
}
