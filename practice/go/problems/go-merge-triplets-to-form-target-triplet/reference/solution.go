package exercise

func mergeTriplets(triplets [][]int, target []int) bool {
	var first bool = false
	var second bool = false
	var third bool = false
	for _, triple := range triplets {
		if triple[0] <= target[0] && triple[1] <= target[1] && triple[2] <= target[2] {
			first = first || triple[0] == target[0]
			second = second || triple[1] == target[1]
			third = third || triple[2] == target[2]
		}
	}
	return first && second && third
}
