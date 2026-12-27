import java.util.Comparator

class Solution {
  def higher[T](first: T, second: T, compare: Comparator[T]): T =
    if (compare.compare(first, second) >= 0) first else second
}
