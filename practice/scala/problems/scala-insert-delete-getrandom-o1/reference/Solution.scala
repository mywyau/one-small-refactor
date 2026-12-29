import scala.collection.mutable
import scala.util.Random

class RandomizedSet:
  private val values = mutable.ArrayBuffer.empty[Int]
  private val indices = mutable.Map.empty[Int, Int]

  def insert(value: Int): Boolean =
    if indices.contains(value) then return false
    indices(value) = values.size
    values += value
    true

  def remove(value: Int): Boolean =
    indices.remove(value) match
      case None => false
      case Some(index) =>
        val lastIndex = values.size - 1
        if index != lastIndex then
          val last = values(lastIndex)
          values(index) = last
          indices(last) = index
        values.remove(lastIndex)
        true

  def getRandom(): Int =
    values(Random.nextInt(values.size))
