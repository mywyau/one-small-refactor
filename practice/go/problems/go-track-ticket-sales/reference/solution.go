package exercise

func trackSales(size int, operations [][]int) []int {
	tree := make([]int64, size+1)
	answers := []int{}
	for _, operation := range operations {
		if operation[0] == 0 {
			index := operation[1] + 1
			for index <= size {
				tree[index] += int64(operation[2])
				index += index & -index
			}
		} else {
			total := sumBefore(tree, operation[2]+1) - sumBefore(tree, operation[1])
			answers = append(answers, int(total))
		}
	}
	return answers
}

func sumBefore(tree []int64, end int) int64 {
	index := end
	var sumValue int64 = 0
	for index > 0 {
		sumValue += tree[index]
		index -= index & -index
	}
	return sumValue
}
