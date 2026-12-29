export class Solution {
  fullJustify(words: string[], maxWidth: number): string[] {
    const result: string[] = [];
    let first: number = 0;
    while (first < words.length) {
      let end: number = first + 1;
      let letters: number = words[first].length;
      while (end < words.length && letters + words[end].length + end - first <= maxWidth) {
        letters += words[end].length;
        end += 1;
      }
      const gaps: number = end - first - 1;
      const line: string[] = [];
      line.push(words[first]);
      if (end === words.length || gaps === 0) {
        for (let index = first + 1; index < end; index++) {
          line.push(" ");
          line.push(words[index]);
        }
        line.push(" ".repeat(maxWidth - letters - gaps));
      } else {
        const spacesNeeded: number = maxWidth - letters;
        for (let index = 0; index < gaps; index++) {
          let width: number = Math.trunc(spacesNeeded / gaps);
          if (index < spacesNeeded % gaps) {
            width += 1;
          }
          line.push(" ".repeat(width));
          line.push(words[first + index + 1]);
        }
      }
      result.push(line.join(""));
      first = end;
    }
    return result;
  }
}
