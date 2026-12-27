export class Solution {
  higher<T>(first: T, second: T, compare: (left: T, right: T) => number): T {
    return compare(first, second) >= 0 ? first : second;
  }
}
