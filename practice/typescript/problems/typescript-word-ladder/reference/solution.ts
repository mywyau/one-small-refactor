export class Solution {
  ladderLength(beginWord: string, endWord: string, wordList: string[]): number {
    if (beginWord === endWord) {
      return 1;
    }
    const unused: Map<string, number> = new Map<string, number>();
    for (const word of wordList) {
      unused.set(word, 1);
    }
    if ((unused.get(endWord) ?? 0) === 0) {
      return 0;
    }
    unused.set(beginWord, 0);
    const queue: string[] = new Array<string>(wordList.length + 1).fill("");
    queue[0] = beginWord;
    const layers: number[] = new Array<number>(queue.length).fill(0);
    layers[0] = 1;
    let read: number = 0;
    let next: number = 1;
    while (read < next) {
      const word: string = queue[read];
      const length: number = layers[read];
      read += 1;
      for (let index = 0; index < word.length; index++) {
        const before: string = word.slice(0, index);
        const after: string = word.slice(index + 1, word.length);
        for (let letter = 0; letter < 26; letter++) {
          const candidate: string = before + String.fromCharCode("a".charCodeAt(0) + letter) + after;
          if ((unused.get(candidate) ?? 0) !== 0) {
            if (candidate === endWord) {
              return length + 1;
            }
            unused.set(candidate, 0);
            queue[next] = candidate;
            layers[next] = length + 1;
            next += 1;
          }
        }
      }
    }
    return 0;
  }
}
