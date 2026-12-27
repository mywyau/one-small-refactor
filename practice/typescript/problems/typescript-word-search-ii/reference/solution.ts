export class Solution {
  findWords(board: string[][], words: string[]): string[] {
    if (board.length === 0 || board[0].length === 0) {
      return [];
    }
    let capacity: number = 1;
    for (const word of words) {
      capacity += word.length;
    }
    const children: number[][] = Array.from({ length: capacity }, () => new Array<number>(26).fill(0));
    const wordIndex: number[] = new Array<number>(capacity).fill(0);
    let nextNode: number = 1;
    for (let index = 0; index < words.length; index++) {
      let current: number = 0;
      const word: string = words[index];
      for (let position = 0; position < word.length; position++) {
        const letter: number = word[position].charCodeAt(0) - "a".charCodeAt(0);
        if (children[current][letter] === 0) {
          children[current][letter] = nextNode;
          nextNode += 1;
        }
        current = children[current][letter];
      }
      wordIndex[current] = index + 1;
    }
    const result: string[] = new Array<string>(words.length).fill("");
    const count: number[] = new Array<number>(1).fill(0);
    const directions: number[] = [1, 0, -1, 0, 1];
    for (let row = 0; row < board.length; row++) {
      for (let column = 0; column < board[0].length; column++) {
        this.search(board, words, children, wordIndex, directions, result, count, row, column, 0);
      }
    }
    return result.slice(0, count[0]);
  }

  private search(board: string[][], words: string[], children: number[][], wordIndex: number[], directions: number[], result: string[], count: number[], row: number, column: number, parent: number): void {
    const letter: string = board[row][column];
    if (letter === "#") {
      return;
    }
    const nextNode: number = children[parent][letter.charCodeAt(0) - "a".charCodeAt(0)];
    if (nextNode === 0) {
      return;
    }
    if (wordIndex[nextNode] > 0) {
      result[count[0]] = words[wordIndex[nextNode] - 1];
      count[0] += 1;
      wordIndex[nextNode] = 0;
    }
    board[row][column] = "#";
    for (let direction = 0; direction < 4; direction++) {
      const r: number = row + directions[direction];
      const c: number = column + directions[direction + 1];
      if (r >= 0 && r < board.length && c >= 0 && c < board[0].length) {
        this.search(board, words, children, wordIndex, directions, result, count, r, c, nextNode);
      }
    }
    board[row][column] = letter;
  }
}
