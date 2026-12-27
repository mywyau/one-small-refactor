package exercise

func minEatingSpeed(piles []int, h int) int {
	var low int = 1
	var high int = 1
	for _, pile := range piles {
		high = max(high, pile)
	}
	for low < high {
		speed := low + (high-low)/2
		var hours int64 = 0
		for _, pile := range piles {
			hours += int64(((pile-1)/speed + 1))
		}
		if hours > int64(h) {
			low = speed + 1
		} else {
			high = speed
		}
	}
	return low
}
