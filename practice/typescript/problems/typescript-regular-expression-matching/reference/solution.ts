export class Solution {
  isMatch(s: string, p: string): boolean {
    const matches: boolean[][] = Array.from({ length: s.length + 1 }, () => new Array<boolean>(p.length + 1).fill(false));
    matches[0][0] = true;
    for (let column = 2; column < p.length + 1; column++) {
      if (p[column - 1] === "*") {
        matches[0][column] = matches[0][column - 2];
      }
    }
    for (let row = 1; row < s.length + 1; row++) {
      const current: string = s[row - 1];
      for (let column = 1; column < p.length + 1; column++) {
        const token: string = p[column - 1];
        if (token === "*" && column >= 2) {
          const previous: string = p[column - 2];
          matches[row][column] = matches[row][column - 2] || (previous === "." || previous === current) && matches[row - 1][column];
        } else if (token === "." || token === current) {
          matches[row][column] = matches[row - 1][column - 1];
        }
      }
    }
    return matches[s.length][p.length];
  }
}
