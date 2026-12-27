package exercise

type trieNode struct {
	children [26]*trieNode
	terminal bool
}

type WordDictionary struct {
	root trieNode
}

func NewWordDictionary() *WordDictionary {
	return &WordDictionary{}
}

func (w *WordDictionary) AddWord(word string) {
	node := &w.root
	for i := range len(word) {
		letter := word[i] - 'a'
		if node.children[letter] == nil {
			node.children[letter] = &trieNode{}
		}
		node = node.children[letter]
	}
	node.terminal = true
}

func (w *WordDictionary) Search(word string) bool {
	return matches(&w.root, word, 0)
}

func matches(node *trieNode, word string, index int) bool {
	if node == nil {
		return false
	}
	if index == len(word) {
		return node.terminal
	}
	if word[index] != '.' {
		return matches(node.children[word[index]-'a'], word, index+1)
	}
	for _, child := range node.children {
		if matches(child, word, index+1) {
			return true
		}
	}
	return false
}
