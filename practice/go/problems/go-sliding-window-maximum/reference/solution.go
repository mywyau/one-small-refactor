package exercise

func maxSlidingWindow(nums []int, k int) []int {
	if k <= 0 || k > len(nums) {
		return []int{}
	}
	result := make([]int, len(nums)-k+1)
	deque := make([]int, len(nums))
	var front int = 0
	var back int = 0
	for index := 0; index < len(nums); index++ {
		if front < back && deque[front] <= index-k {
			front += 1
		}
		for front < back && nums[deque[back-1]] <= nums[index] {
			back -= 1
		}
		deque[back] = index
		back += 1
		if index+1 >= k {
			result[index-k+1] = nums[deque[front]]
		}
	}
	return result
}
