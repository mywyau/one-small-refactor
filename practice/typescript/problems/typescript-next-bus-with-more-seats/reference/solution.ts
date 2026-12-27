export class Solution {
  nextLargerWait(seats: number[]): number[] {
    const result: number[] = new Array<number>(seats.length).fill(0);
    const waiting: number[] = new Array<number>(seats.length).fill(0);
    let count: number = 0;
    for (let i = 0; i < seats.length; i++) {
      while (count > 0 && seats[waiting[count - 1]] < seats[i]) {
        count -= 1;
        const bus: number = waiting[count];
        result[bus] = i - bus;
      }
      waiting[count] = i;
      count += 1;
    }
    return result;
  }
}
