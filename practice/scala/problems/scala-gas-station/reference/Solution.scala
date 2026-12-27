class Solution {
  def canCompleteCircuit(gas: Array[Int], cost: Array[Int]): Int = {
    var start: Int = 0
    var tank: Int = 0
    var total: Int = 0
    locally {
      var station = 0
      while (station < gas.length) {
        val contribution: Int = gas(station) - cost(station)
        total += contribution
        tank += contribution
        if (tank < 0) {
          start = station + 1
          tank = 0
        }
        station += 1
      }
    }
    if (total < 0) {
      return -1
    }
    return start
  }
}
