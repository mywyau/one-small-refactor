package exercise

func selectionSort(nums []int) {
	for start := 0; start < len(nums)-1; start++ {
		minimum := start
		for index := start + 1; index < len(nums); index++ {
			if nums[index] < nums[minimum] {
				minimum = index
			}
		}
		if minimum != start {
			nums[start], nums[minimum] = nums[minimum], nums[start]
		}
	}
}
