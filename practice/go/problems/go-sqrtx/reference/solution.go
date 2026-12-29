package exercise

func mySqrt(x int) int {
	var left int = 1
	right := x
	for left <= right {
		middle := left + (right-left)/2
		if middle <= x/middle {
			left = middle + 1
		} else {
			right = middle - 1
		}
	}
	return right
}
