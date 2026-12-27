package exercise

func twoSum(numbers []int, target int) []int {
	var left int = 0
	right := len(numbers) - 1
	for left < right {
		total := int64(numbers[left]) + int64(numbers[right])
		if total == int64(target) {
			return []int{left + 1, right + 1}
		}
		if total < int64(target) {
			left += 1
		} else {
			right -= 1
		}
	}
	return []int{}
}
