package exercise

func majorityElement(nums []int) int {
	candidate := nums[0]
	var balance int = 0
	for _, value := range nums {
		if balance == 0 {
			candidate = value
		}
		if value == candidate {
			balance += 1
		} else {
			balance -= 1
		}
	}
	return candidate
}
