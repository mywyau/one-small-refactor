export class Solution {
  patternPositions(text: string, pattern: string): number[] {
    if (pattern.length === 0) {
      return [];
    }
    const fallback: number[] = new Array<number>(pattern.length).fill(0);
    let matched: number = 0;
    for (let index = 1; index < pattern.length; index++) {
      while (matched > 0 && pattern[matched] !== pattern[index]) {
        matched = fallback[matched - 1];
      }
      if (pattern[matched] === pattern[index]) {
        matched += 1;
      }
      fallback[index] = matched;
    }
    matched = 0;
    const positions: number[] = [];
    for (let index = 0; index < text.length; index++) {
      while (matched > 0 && pattern[matched] !== text[index]) {
        matched = fallback[matched - 1];
      }
      if (pattern[matched] === text[index]) {
        matched += 1;
      }
      if (matched === pattern.length) {
        positions.push(index - pattern.length + 1);
        matched = fallback[matched - 1];
      }
    }
    return positions;
  }
}
