import java.util.regex.Pattern
import scala.jdk.CollectionConverters.*

class Solution {
  def simplifyPath(path: String): String = {
    val segments: Array[String] = path.split(Pattern.quote("/"), -1)
    val directories: java.util.List[String] = new java.util.ArrayList[String]()
    for (segment <- segments) {
      if (segment == "..") {
        if (directories.size() > 0) {
          directories.remove(directories.size() - 1)
        }
      } else if (segment != "" && segment != ".") {
        directories.add(segment)
      }
    }
    return "/" + directories.asScala.mkString("/")
  }
}
