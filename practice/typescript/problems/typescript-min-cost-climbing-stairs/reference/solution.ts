export class Solution {
  minCostClimbingStairs(cost: number[]): number {
    let twoBack: number = 0;
    let oneBack: number = 0;
    for (const price of cost) {
      const current: number = price + Math.min(oneBack, twoBack);
      twoBack = oneBack;
      oneBack = current;
    }
    return Math.min(oneBack, twoBack);
  }
}
