class Pair[L, R](leftValue: L, rightValue: R) {
  def left(): L = leftValue
  def right(): R = rightValue
  def swap(): Pair[R, L] = new Pair(rightValue, leftValue)
}
