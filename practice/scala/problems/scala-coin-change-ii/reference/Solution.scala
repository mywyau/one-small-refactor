class Solution {
  def change(amount: Int, coins: Array[Int]): Int = {
    val combinations: Array[Int] = Array.ofDim[Int](amount + 1)
    combinations(0) = 1
    for (coin <- coins) {
      locally {
        var subtotal = coin
        while (subtotal < amount + 1) {
          combinations(subtotal) += combinations(subtotal - coin)
          subtotal += 1
        }
      }
    }
    return combinations(amount)
  }
}
