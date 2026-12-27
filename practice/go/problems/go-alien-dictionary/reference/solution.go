package exercise

func alienOrder(words []string) string {
	zero := int('a')
	seen := make([]bool, 26)
	edges := make([][]bool, 26)
	for row := range edges {
		edges[row] = make([]bool, 26)
	}
	incoming := make([]int, 26)
	var total int = 0
	for _, word := range words {
		for index := 0; index < len(word); index++ {
			letter := int(word[index]) - zero
			if !seen[letter] {
				seen[letter] = true
				total += 1
			}
		}
	}
	for index := 1; index < len(words); index++ {
		first := words[index-1]
		second := words[index]
		var shared int = 0
		width := min(len(first), len(second))
		for shared < width && first[shared] == second[shared] {
			shared += 1
		}
		if shared == width {
			if len(first) > len(second) {
				return ""
			}
		} else {
			earlier := int(first[shared]) - zero
			later := int(second[shared]) - zero
			if !edges[earlier][later] {
				edges[earlier][later] = true
				incoming[later] += 1
			}
		}
	}
	queue := make([]int, total)
	var next int = 0
	for letter := 0; letter < 26; letter++ {
		if seen[letter] && incoming[letter] == 0 {
			queue[next] = letter
			next += 1
		}
	}
	var read int = 0
	result := make([]byte, total)
	for read < next {
		letter := queue[read]
		result[read] = byte((zero + letter))
		read += 1
		for later := 0; later < 26; later++ {
			if edges[letter][later] {
				incoming[later] -= 1
				if incoming[later] == 0 {
					queue[next] = later
					next += 1
				}
			}
		}
	}
	if next != total {
		return ""
	}
	return string(result[0:])
}
