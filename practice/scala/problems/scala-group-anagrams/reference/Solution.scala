import scala.jdk.CollectionConverters.*

class Solution {
  def groupAnagrams(strs: Array[String]): java.util.List[java.util.List[String]] = {
    val groups = strs.toSeq.groupBy(word => word.codePoints().toArray.sorted.toSeq)
    groups.valuesIterator.map(_.asJava).toList.asJava
  }
}
