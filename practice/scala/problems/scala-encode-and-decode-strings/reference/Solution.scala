import scala.collection.mutable.ArrayBuffer
import scala.jdk.CollectionConverters.*

class Codec {
  def encode(strs: java.util.List[String]): String = {
    val encoded = new StringBuilder
    for (value <- strs.asScala) {
      encoded.append(value.length).append(':').append(value)
    }
    encoded.toString
  }

  def decode(s: String): java.util.List[String] = {
    val result = ArrayBuffer.empty[String]
    var cursor = 0
    while (cursor < s.length) {
      val separator = s.indexOf(':', cursor)
      val length = s.substring(cursor, separator).toInt
      val start = separator + 1
      cursor = start + length
      result += s.substring(start, cursor)
    }
    result.asJava
  }
}
