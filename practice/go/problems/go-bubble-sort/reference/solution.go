package exercise

func bubbleSort(nums []int) {
	for end := len(nums) - 1; end > 0; end-- {
		swapped := false
		for index := 0; index < end; index++ {
			if nums[index] > nums[index+1] {
				nums[index], nums[index+1] = nums[index+1], nums[index]
				swapped = true
			}
		}
		if !swapped {
			break
		}
	}
}
