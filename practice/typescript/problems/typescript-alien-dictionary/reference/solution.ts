export class Solution {
  alienOrder(words: string[]): string {
    const zero: number = "a".charCodeAt(0);
    const seen: boolean[] = new Array<boolean>(26).fill(false);
    const edges: boolean[][] = Array.from({ length: 26 }, () => new Array<boolean>(26).fill(false));
    const incoming: number[] = new Array<number>(26).fill(0);
    let total: number = 0;
    for (const word of words) {
      for (let index = 0; index < word.length; index++) {
        const letter: number = word[index].charCodeAt(0) - zero;
        if (!seen[letter]) {
          seen[letter] = true;
          total += 1;
        }
      }
    }
    for (let index = 1; index < words.length; index++) {
      const first: string = words[index - 1];
      const second: string = words[index];
      let shared: number = 0;
      const width: number = Math.min(first.length, second.length);
      while (shared < width && first[shared] === second[shared]) {
        shared += 1;
      }
      if (shared === width) {
        if (first.length > second.length) {
          return "";
        }
      } else {
        const earlier: number = first[shared].charCodeAt(0) - zero;
        const later: number = second[shared].charCodeAt(0) - zero;
        if (!edges[earlier][later]) {
          edges[earlier][later] = true;
          incoming[later] += 1;
        }
      }
    }
    const queue: number[] = new Array<number>(total).fill(0);
    let next: number = 0;
    for (let letter = 0; letter < 26; letter++) {
      if (seen[letter] && incoming[letter] === 0) {
        queue[next] = letter;
        next += 1;
      }
    }
    let read: number = 0;
    const result: string[] = new Array<string>(total).fill('\0');
    while (read < next) {
      const letter: number = queue[read];
      result[read] = String.fromCharCode(zero + letter);
      read += 1;
      for (let later = 0; later < 26; later++) {
        if (edges[letter][later]) {
          incoming[later] -= 1;
          if (incoming[later] === 0) {
            queue[next] = later;
            next += 1;
          }
        }
      }
    }
    if (next !== total) {
      return "";
    }
    return result.slice(0).join("");
  }
}
