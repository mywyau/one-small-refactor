export class Solution {
  trackSales(size: number, operations: number[][]): number[] {
    const tree: number[] = new Array<number>(size + 1).fill(0);
    const answers: number[] = [];
    for (const operation of operations) {
      if (operation[0] === 0) {
        let index: number = operation[1] + 1;
        while (index <= size) {
          tree[index] += operation[2];
          index += index & -index;
        }
      } else {
        const total: number = this.sumBefore(tree, operation[2] + 1) - this.sumBefore(tree, operation[1]);
        answers.push((total | 0));
      }
    }
    return answers;
  }

  private sumBefore(tree: number[], end: number): number {
    let index: number = end;
    let sumValue: number = 0;
    while (index > 0) {
      sumValue += tree[index];
      index -= index & -index;
    }
    return sumValue;
  }
}
