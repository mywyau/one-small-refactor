class WordDictionary {
    private static class TrieNode {
        final TrieNode[] children = new TrieNode[26];
        boolean terminal;
    }

    private final TrieNode root = new TrieNode();

    public void addWord(String word) {
        TrieNode node = root;
        for (int index = 0; index < word.length(); index++) {
            int letter = word.charAt(index) - 'a';
            if (node.children[letter] == null) {
                node.children[letter] = new TrieNode();
            }
            node = node.children[letter];
        }
        node.terminal = true;
    }

    public boolean search(String word) {
        return matches(root, word, 0);
    }

    private boolean matches(TrieNode node, String word, int index) {
        if (node == null) {
            return false;
        }
        if (index == word.length()) {
            return node.terminal;
        }
        char letter = word.charAt(index);
        if (letter != '.') {
            return matches(node.children[letter - 'a'], word, index + 1);
        }
        for (TrieNode child : node.children) {
            if (matches(child, word, index + 1)) {
                return true;
            }
        }
        return false;
    }
}
