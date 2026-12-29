package exercise

func candy(ratings []int) int {
	minimums := make([]int, len(ratings))
	for index := 0; index < len(ratings); index++ {
		minimums[index] = 1
		if index > 0 && ratings[index] > ratings[index-1] {
			minimums[index] = minimums[index-1] + 1
		}
	}
	var total int = 0
	for index := len(ratings) - 1; index > -1; index-- {
		if index+1 < len(ratings) && ratings[index] > ratings[index+1] {
			minimums[index] = max(minimums[index], 1+minimums[index+1])
		}
		total += minimums[index]
	}
	return total
}
