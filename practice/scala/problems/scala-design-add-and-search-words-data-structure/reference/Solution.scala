import scala.collection.mutable

class WordDictionary {
  private class TrieNode {
    val children = mutable.Map.empty[Char, TrieNode]
    var terminal = false
  }

  private val root = new TrieNode

  def addWord(word: String): Unit = {
    var node = root
    for (letter <- word) {
      node = node.children.getOrElseUpdate(letter, new TrieNode)
    }
    node.terminal = true
  }

  def search(word: String): Boolean = {
    def matches(node: TrieNode, index: Int): Boolean = {
      if (index == word.length) {
        node.terminal
      } else if (word(index) == '.') {
        node.children.valuesIterator.exists(child => matches(child, index + 1))
      } else {
        node.children.get(word(index)).exists(child => matches(child, index + 1))
      }
    }

    matches(root, 0)
  }
}
