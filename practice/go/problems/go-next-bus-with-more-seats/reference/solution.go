package exercise

func nextLargerWait(seats []int) []int {
	result := make([]int, len(seats))
	waiting := make([]int, len(seats))
	var count int = 0
	for i := 0; i < len(seats); i++ {
		for count > 0 && seats[waiting[count-1]] < seats[i] {
			count -= 1
			bus := waiting[count]
			result[bus] = i - bus
		}
		waiting[count] = i
		count += 1
	}
	return result
}
