class Solution {
  def kthManagers(parents: Array[Int], queries: Array[Array[Int]]): Array[Int] = {
    val jumps: Array[Array[Int]] = Array.ofDim[Int](30, parents.length)
    locally {
      var employee = 0
      while (employee < parents.length) {
        jumps(0)(employee) = parents(employee)
        employee += 1
      }
    }
    locally {
      var bit = 1
      while (bit < jumps.length) {
        locally {
          var employee = 0
          while (employee < parents.length) {
            val middle: Int = jumps(bit - 1)(employee)
            jumps(bit)(employee) = -1
            if (middle != -1) {
              jumps(bit)(employee) = jumps(bit - 1)(middle)
            }
            employee += 1
          }
        }
        bit += 1
      }
    }
    val results: Array[Int] = Array.ofDim[Int](queries.length)
    locally {
      var index = 0
      while (index < queries.length) {
        var employee: Int = queries(index)(0)
        var levels: Int = queries(index)(1)
        var bit: Int = 0
        while (levels > 0 && employee != -1) {
          if ((levels & 1) != 0) {
            employee = jumps(bit)(employee)
          }
          levels = levels >> 1
          bit += 1
        }
        results(index) = employee
        index += 1
      }
    }
    return results
  }
}
