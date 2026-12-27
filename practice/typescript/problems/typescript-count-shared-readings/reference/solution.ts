export class Solution {
  countSharedReadings(first: number[], second: number[]): number {
    let firstIndex = 0;
    let secondIndex = 0;
    let matches = 0;
    while (firstIndex < first.length && secondIndex < second.length) {
      if (first[firstIndex] < second[secondIndex]) {
        firstIndex++;
      } else if (first[firstIndex] > second[secondIndex]) {
        secondIndex++;
      } else {
        matches++;
        firstIndex++;
        secondIndex++;
      }
    }
    return matches;
  }
}
