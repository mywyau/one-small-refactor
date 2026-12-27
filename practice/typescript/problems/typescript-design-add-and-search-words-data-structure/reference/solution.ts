class TrieNode {
  readonly children = new Map<string, TrieNode>();
  terminal = false;
}

export class WordDictionary {
  private readonly root = new TrieNode();

  addWord(word: string): void {
    let node = this.root;
    for (const letter of word) {
      let child = node.children.get(letter);
      if (child === undefined) {
        child = new TrieNode();
        node.children.set(letter, child);
      }
      node = child;
    }
    node.terminal = true;
  }

  search(word: string): boolean {
    const matches = (node: TrieNode, index: number): boolean => {
      if (index === word.length) {
        return node.terminal;
      }
      const letter = word[index];
      if (letter !== ".") {
        const child = node.children.get(letter);
        return child !== undefined && matches(child, index + 1);
      }
      for (const child of node.children.values()) {
        if (matches(child, index + 1)) {
          return true;
        }
      }
      return false;
    };
    return matches(this.root, 0);
  }
}
