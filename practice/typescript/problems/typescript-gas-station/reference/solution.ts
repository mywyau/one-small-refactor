export class Solution {
  canCompleteCircuit(gas: number[], cost: number[]): number {
    let start: number = 0;
    let tank: number = 0;
    let total: number = 0;
    for (let station = 0; station < gas.length; station++) {
      const contribution: number = gas[station] - cost[station];
      total += contribution;
      tank += contribution;
      if (tank < 0) {
        start = station + 1;
        tank = 0;
      }
    }
    if (total < 0) {
      return -1;
    }
    return start;
  }
}
