package exercise

func applyUpdates(size int, updates [][]int) []int {
	difference := make([]int, size)
	for _, update := range updates {
		first := update[0]
		last := update[1]
		change := update[2]
		difference[first] += change
		if last+1 < size {
			difference[last+1] -= change
		}
	}
	for index := 1; index < size; index++ {
		difference[index] += difference[index-1]
	}
	return difference
}
