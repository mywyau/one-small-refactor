package exercise

func rangePeaks(readings []int, operations [][]int) []int {
	size := len(readings)
	tree := make([]int, 2*size)
	for index := 0; index < size; index++ {
		tree[size+index] = readings[index]
	}
	for index := size - 1; index > 0; index-- {
		tree[index] = max(tree[2*index], tree[2*index+1])
	}
	answers := []int{}
	for _, operation := range operations {
		if operation[0] == 0 {
			index := size + operation[1]
			tree[index] = operation[2]
			index = index / 2
			for index > 0 {
				tree[index] = max(tree[2*index], tree[2*index+1])
				index = index / 2
			}
		} else {
			left := size + operation[1]
			right := size + operation[2] + 1
			peak := -1000001
			for left < right {
				if left%2 == 1 {
					peak = max(peak, tree[left])
					left += 1
				}
				if right%2 == 1 {
					right -= 1
					peak = max(peak, tree[right])
				}
				left = left / 2
				right = right / 2
			}
			answers = append(answers, peak)
		}
	}
	return answers
}
