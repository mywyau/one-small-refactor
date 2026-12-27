export class Solution {
  rangePeaks(readings: number[], operations: number[][]): number[] {
    const size: number = readings.length;
    const tree: number[] = new Array<number>(2 * size).fill(0);
    for (let index = 0; index < size; index++) {
      tree[size + index] = readings[index];
    }
    for (let index = size - 1; index > 0; index--) {
      tree[index] = Math.max(tree[2 * index], tree[2 * index + 1]);
    }
    const answers: number[] = [];
    for (const operation of operations) {
      if (operation[0] === 0) {
        let index: number = size + operation[1];
        tree[index] = operation[2];
        index = Math.trunc(index / 2);
        while (index > 0) {
          tree[index] = Math.max(tree[2 * index], tree[2 * index + 1]);
          index = Math.trunc(index / 2);
        }
      } else {
        let left: number = size + operation[1];
        let right: number = size + operation[2] + 1;
        let peak: number = -1000001;
        while (left < right) {
          if (left % 2 === 1) {
            peak = Math.max(peak, tree[left]);
            left += 1;
          }
          if (right % 2 === 1) {
            right -= 1;
            peak = Math.max(peak, tree[right]);
          }
          left = Math.trunc(left / 2);
          right = Math.trunc(right / 2);
        }
        answers.push(peak);
      }
    }
    return answers;
  }
}
