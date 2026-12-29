package exercise

func minMutation(startGene string, endGene string, bank []string) int {
	if startGene == endGene {
		return 0
	}
	queue := make([]string, len(bank)+1)
	distances := make([]int, len(bank)+1)
	used := make([]bool, len(bank))
	queue[0] = startGene
	var read int = 0
	var end int = 1
	for read < end {
		gene := queue[read]
		distance := distances[read]
		read += 1
		for index := 0; index < len(bank); index++ {
			if !used[index] && adjacent(gene, bank[index]) {
				if bank[index] == endGene {
					return distance + 1
				}
				used[index] = true
				queue[end] = bank[index]
				distances[end] = distance + 1
				end += 1
			}
		}
	}
	return -1
}

func adjacent(a string, b string) bool {
	var changes int = 0
	for index := 0; index < len(a); index++ {
		if a[index] != b[index] {
			changes += 1
		}
	}
	return changes == 1
}
