package exercise

func lengthOfLis(nums []int) int {
	smallestTails := make([]int, len(nums))
	var length int = 0
	for _, value := range nums {
		var left int = 0
		right := length
		for left < right {
			mid := left + (right-left)/2
			if smallestTails[mid] < value {
				left = mid + 1
			} else {
				right = mid
			}
		}
		smallestTails[left] = value
		if left == length {
			length += 1
		}
	}
	return length
}
