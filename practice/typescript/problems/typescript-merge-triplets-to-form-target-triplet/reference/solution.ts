export class Solution {
  mergeTriplets(triplets: number[][], target: number[]): boolean {
    let first: boolean = false;
    let second: boolean = false;
    let third: boolean = false;
    for (const triple of triplets) {
      if (triple[0] <= target[0] && triple[1] <= target[1] && triple[2] <= target[2]) {
        first = first || triple[0] === target[0];
        second = second || triple[1] === target[1];
        third = third || triple[2] === target[2];
      }
    }
    return first && second && third;
  }
}
