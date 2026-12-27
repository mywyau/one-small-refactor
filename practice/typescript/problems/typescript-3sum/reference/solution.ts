export class Solution {
  threeSum(nums: number[]): number[][] {
    const sortedValues: number[] = nums.slice();
    sortedValues.sort((a, b) => a - b);
    const triplets: number[][] = [];
    for (let index = 0; index < sortedValues.length - 2; index++) {
      const first: number = sortedValues[index];
      if (first <= 0 && (index === 0 || sortedValues[index - 1] !== first)) {
        let left: number = index + 1;
        let right: number = sortedValues.length - 1;
        while (left < right) {
          const total: number = first + sortedValues[left] + sortedValues[right];
          if (total < 0) {
            left += 1;
          } else if (total > 0) {
            right -= 1;
          } else {
            const triplet: number[] = [];
            triplet.push(first);
            triplet.push(sortedValues[left]);
            triplet.push(sortedValues[right]);
            triplets.push(triplet);
            left += 1;
            right -= 1;
            while (left < right && sortedValues[left] === sortedValues[left - 1]) {
              left += 1;
            }
            while (left < right && sortedValues[right] === sortedValues[right + 1]) {
              right -= 1;
            }
          }
        }
      }
    }
    return triplets;
  }
}
