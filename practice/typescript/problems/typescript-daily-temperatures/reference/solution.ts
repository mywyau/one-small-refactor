export class Solution {
  dailyTemperatures(temperatures: number[]): number[] {
    const days: number = temperatures.length;
    const waits: number[] = new Array<number>(days).fill(0);
    const stack: number[] = new Array<number>(days).fill(0);
    let size: number = 0;
    for (let day = 0; day < days; day++) {
      while (size > 0 && temperatures[stack[size - 1]] < temperatures[day]) {
        size -= 1;
        const earlier: number = stack[size];
        waits[earlier] = day - earlier;
      }
      stack[size] = day;
      size += 1;
    }
    return waits;
  }
}
