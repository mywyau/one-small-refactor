package exercise

func findDuplicate(nums []int) int {
	slow := nums[0]
	fast := nums[nums[0]]
	for slow != fast {
		slow = nums[slow]
		fast = nums[nums[fast]]
	}
	var entrance int = 0
	for entrance != slow {
		entrance = nums[entrance]
		slow = nums[slow]
	}
	return entrance
}
