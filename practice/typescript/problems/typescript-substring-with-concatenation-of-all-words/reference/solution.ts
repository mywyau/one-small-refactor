export class Solution {
  findSubstring(s: string, words: string[]): number[] {
    const result: number[] = [];
    if (words.length === 0) {
      return result;
    }
    const width: number = words[0].length;
    const required: Map<string, number> = new Map<string, number>();
    for (const word of words) {
      required.set(word, (required.get(word) ?? 0) + 1);
    }
    for (let offset = 0; offset < width; offset++) {
      let left: number = offset;
      let right: number = offset;
      let count: number = 0;
      let seen: Map<string, number> = new Map<string, number>();
      while (right + width <= s.length) {
        const incoming: string = s.slice(right, right + width);
        right += width;
        if ((required.get(incoming) ?? 0) === 0) {
          left = right;
          count = 0;
          seen = new Map<string, number>();
        } else {
          seen.set(incoming, (seen.get(incoming) ?? 0) + 1);
          count += 1;
          while ((seen.get(incoming) ?? 0) > (required.get(incoming) ?? 0)) {
            const outgoing: string = s.slice(left, left + width);
            seen.set(outgoing, (seen.get(outgoing) ?? 0) - 1);
            left += width;
            count -= 1;
          }
          if (count === words.length) {
            result.push(left);
          }
        }
      }
    }
    return result;
  }
}
