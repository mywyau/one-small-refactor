package exercise

func insertionSort(nums []int) {
	for index := 1; index < len(nums); index++ {
		value := nums[index]
		position := index
		for position > 0 && nums[position-1] > value {
			nums[position] = nums[position-1]
			position--
		}
		nums[position] = value
	}
}
