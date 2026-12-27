package exercise

func ladderLength(beginWord string, endWord string, wordList []string) int {
	if beginWord == endWord {
		return 1
	}
	unused := make(map[string]int)
	for _, word := range wordList {
		unused[word] = 1
	}
	if unused[endWord] == 0 {
		return 0
	}
	unused[beginWord] = 0
	queue := make([]string, len(wordList)+1)
	queue[0] = beginWord
	layers := make([]int, len(queue))
	layers[0] = 1
	var read int = 0
	var next int = 1
	for read < next {
		word := queue[read]
		length := layers[read]
		read += 1
		for index := 0; index < len(word); index++ {
			before := word[0:index]
			after := word[index+1 : len(word)]
			for letter := 0; letter < 26; letter++ {
				candidate := before + string(rune(int('a')+letter)) + after
				if unused[candidate] != 0 {
					if candidate == endWord {
						return length + 1
					}
					unused[candidate] = 0
					queue[next] = candidate
					layers[next] = length + 1
					next += 1
				}
			}
		}
	}
	return 0
}
